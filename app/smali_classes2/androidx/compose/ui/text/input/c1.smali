.class public final Landroidx/compose/ui/text/input/c1;
.super Ljava/lang/Object;
.source "TextInputServiceAndroid.android.kt"

# interfaces
.implements Landroidx/compose/ui/text/input/q0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/input/c1$a;,
        Landroidx/compose/ui/text/input/c1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextInputServiceAndroid.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputServiceAndroid.android.kt\nandroidx/compose/ui/text/input/TextInputServiceAndroid\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,582:1\n1107#2:583\n1085#2,2:584\n643#3,2:586\n424#3,8:589\n1#4:588\n*S KotlinDebug\n*F\n+ 1 TextInputServiceAndroid.android.kt\nandroidx/compose/ui/text/input/TextInputServiceAndroid\n*L\n116#1:583\n116#1:584,2\n257#1:586,2\n334#1:589,8\n*E\n"
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this class in foundation is used by the legacy BasicTextField."
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00bc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001:\u0001.B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bB\u0019\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000c\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\n\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 JM\u0010+\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0018\u0010(\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\'0&\u0012\u0004\u0012\u00020\u00100%2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00100%H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010-\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008-\u0010\u0014J\u000f\u0010.\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008.\u0010\u0014J\u000f\u0010/\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008/\u0010\u0014J\u000f\u00100\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u00080\u0010\u0014J!\u00103\u001a\u00020\u00102\u0008\u00101\u001a\u0004\u0018\u00010!2\u0006\u00102\u001a\u00020!H\u0016\u00a2\u0006\u0004\u00083\u00104J\u0017\u00107\u001a\u00020\u00102\u0006\u00106\u001a\u000205H\u0017\u00a2\u0006\u0004\u00087\u00108JK\u0010B\u001a\u00020\u00102\u0006\u00109\u001a\u00020!2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u00100%2\u0006\u0010@\u001a\u0002052\u0006\u0010A\u001a\u000205H\u0016\u00a2\u0006\u0004\u0008B\u0010CR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010D\u001a\u0004\u0008E\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010GR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u0010HR\u0016\u0010J\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010IR(\u0010(\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\'0&\u0012\u0004\u0012\u00020\u00100%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010KR\"\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00100%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u0010KR$\u0010O\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008B\u0010L\u001a\u0004\u0008M\u0010NR\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010PR\"\u0010V\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020S0R0Q8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u001b\u0010\\\u001a\u00020W8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008X\u0010Y\u001a\u0004\u0008Z\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR\u001a\u0010h\u001a\u0008\u0012\u0004\u0012\u00020\u000e0e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008f\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008j\u0010k\u00a8\u0006m"
    }
    d2 = {
        "Landroidx/compose/ui/text/input/c1;",
        "Landroidx/compose/ui/text/input/q0;",
        "Landroid/view/View;",
        "view",
        "Landroidx/compose/ui/input/pointer/i;",
        "rootPositionCalculator",
        "Landroidx/compose/ui/text/input/x;",
        "inputMethodManager",
        "Ljava/util/concurrent/Executor;",
        "inputCommandProcessorExecutor",
        "<init>",
        "(Landroid/view/View;Landroidx/compose/ui/input/pointer/i;Landroidx/compose/ui/text/input/x;Ljava/util/concurrent/Executor;)V",
        "positionCalculator",
        "(Landroid/view/View;Landroidx/compose/ui/input/pointer/i;)V",
        "Landroidx/compose/ui/text/input/c1$a;",
        "command",
        "",
        "w",
        "(Landroidx/compose/ui/text/input/c1$a;)V",
        "t",
        "()V",
        "v",
        "",
        "visible",
        "y",
        "(Z)V",
        "Landroid/view/inputmethod/EditorInfo;",
        "outAttrs",
        "Landroid/view/inputmethod/InputConnection;",
        "o",
        "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;",
        "s",
        "()Z",
        "Landroidx/compose/ui/text/input/y0;",
        "value",
        "Landroidx/compose/ui/text/input/u;",
        "imeOptions",
        "Lkotlin/Function1;",
        "",
        "Landroidx/compose/ui/text/input/j;",
        "onEditCommand",
        "Landroidx/compose/ui/text/input/t;",
        "onImeActionPerformed",
        "h",
        "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V",
        "d",
        "a",
        "f",
        "e",
        "oldValue",
        "newValue",
        "b",
        "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/y0;)V",
        "Lo0/j;",
        "rect",
        "c",
        "(Lo0/j;)V",
        "textFieldValue",
        "Landroidx/compose/ui/text/input/m0;",
        "offsetMapping",
        "Landroidx/compose/ui/text/m4;",
        "textLayoutResult",
        "Landroidx/compose/ui/graphics/v3;",
        "textFieldToRootTransform",
        "innerTextFieldBounds",
        "decorationBoxBounds",
        "g",
        "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lkotlin/jvm/functions/Function1;Lo0/j;Lo0/j;)V",
        "Landroid/view/View;",
        "r",
        "()Landroid/view/View;",
        "Landroidx/compose/ui/text/input/x;",
        "Ljava/util/concurrent/Executor;",
        "Z",
        "editorHasFocus",
        "Lkotlin/jvm/functions/Function1;",
        "Landroidx/compose/ui/text/input/y0;",
        "q",
        "()Landroidx/compose/ui/text/input/y0;",
        "state",
        "Landroidx/compose/ui/text/input/u;",
        "",
        "Ljava/lang/ref/WeakReference;",
        "Landroidx/compose/ui/text/input/r0;",
        "i",
        "Ljava/util/List;",
        "ics",
        "Landroid/view/inputmethod/BaseInputConnection;",
        "j",
        "Lkotlin/Lazy;",
        "p",
        "()Landroid/view/inputmethod/BaseInputConnection;",
        "baseInputConnection",
        "Landroid/graphics/Rect;",
        "k",
        "Landroid/graphics/Rect;",
        "focusedRect",
        "Landroidx/compose/ui/text/input/f;",
        "l",
        "Landroidx/compose/ui/text/input/f;",
        "cursorAnchorInfoController",
        "Landroidx/compose/runtime/collection/d;",
        "m",
        "Landroidx/compose/runtime/collection/d;",
        "textInputCommandQueue",
        "Ljava/lang/Runnable;",
        "n",
        "Ljava/lang/Runnable;",
        "frameCallback",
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
        "SMAP\nTextInputServiceAndroid.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputServiceAndroid.android.kt\nandroidx/compose/ui/text/input/TextInputServiceAndroid\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,582:1\n1107#2:583\n1085#2,2:584\n643#3,2:586\n424#3,8:589\n1#4:588\n*S KotlinDebug\n*F\n+ 1 TextInputServiceAndroid.android.kt\nandroidx/compose/ui/text/input/TextInputServiceAndroid\n*L\n116#1:583\n116#1:584,2\n257#1:586,2\n334#1:589,8\n*E\n"
    }
.end annotation


# static fields
.field public static final o:I = 0x8


# instance fields
.field private final a:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/text/input/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/util/concurrent/Executor;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Z

.field private e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/text/input/j;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/input/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Landroidx/compose/ui/text/input/y0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Landroidx/compose/ui/text/input/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/compose/ui/text/input/r0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:Landroid/graphics/Rect;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final l:Landroidx/compose/ui/text/input/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/text/input/c1$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private n:Ljava/lang/Runnable;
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

.method public constructor <init>(Landroid/view/View;Landroidx/compose/ui/input/pointer/i;)V
    .locals 7
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/i;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 21
    new-instance v3, Landroidx/compose/ui/text/input/y;

    invoke-direct {v3, p1}, Landroidx/compose/ui/text/input/y;-><init>(Landroid/view/View;)V

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/input/c1;-><init>(Landroid/view/View;Landroidx/compose/ui/input/pointer/i;Landroidx/compose/ui/text/input/x;Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/view/View;Landroidx/compose/ui/input/pointer/i;Landroidx/compose/ui/text/input/x;Ljava/util/concurrent/Executor;)V
    .locals 7
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/input/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/ui/text/input/c1;->a:Landroid/view/View;

    .line 3
    iput-object p3, p0, Landroidx/compose/ui/text/input/c1;->b:Landroidx/compose/ui/text/input/x;

    .line 4
    iput-object p4, p0, Landroidx/compose/ui/text/input/c1;->c:Ljava/util/concurrent/Executor;

    .line 5
    sget-object p1, Landroidx/compose/ui/text/input/c1$e;->b:Landroidx/compose/ui/text/input/c1$e;

    iput-object p1, p0, Landroidx/compose/ui/text/input/c1;->e:Lkotlin/jvm/functions/Function1;

    .line 6
    sget-object p1, Landroidx/compose/ui/text/input/c1$f;->b:Landroidx/compose/ui/text/input/c1$f;

    iput-object p1, p0, Landroidx/compose/ui/text/input/c1;->f:Lkotlin/jvm/functions/Function1;

    .line 7
    new-instance v0, Landroidx/compose/ui/text/input/y0;

    sget-object p1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    move-result-wide v2

    const/4 v5, 0x4

    const/4 v6, 0x0

    .line 9
    const-string v1, ""

    const/4 v4, 0x0

    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/input/y0;-><init>(Ljava/lang/String;JLandroidx/compose/ui/text/t4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v0, p0, Landroidx/compose/ui/text/input/c1;->g:Landroidx/compose/ui/text/input/y0;

    .line 10
    sget-object p1, Landroidx/compose/ui/text/input/u;->h:Landroidx/compose/ui/text/input/u$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Landroidx/compose/ui/text/input/u;->a()Landroidx/compose/ui/text/input/u;

    move-result-object p1

    .line 12
    iput-object p1, p0, Landroidx/compose/ui/text/input/c1;->h:Landroidx/compose/ui/text/input/u;

    .line 13
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/text/input/c1;->i:Ljava/util/List;

    .line 14
    sget-object p1, Lkotlin/LazyThreadSafetyMode;->NONE:Lkotlin/LazyThreadSafetyMode;

    new-instance p4, Landroidx/compose/ui/text/input/c1$c;

    invoke-direct {p4, p0}, Landroidx/compose/ui/text/input/c1$c;-><init>(Landroidx/compose/ui/text/input/c1;)V

    invoke-static {p1, p4}, Lkotlin/LazyKt;->b(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/ui/text/input/c1;->j:Lkotlin/Lazy;

    .line 15
    new-instance p1, Landroidx/compose/ui/text/input/f;

    invoke-direct {p1, p2, p3}, Landroidx/compose/ui/text/input/f;-><init>(Landroidx/compose/ui/input/pointer/i;Landroidx/compose/ui/text/input/x;)V

    iput-object p1, p0, Landroidx/compose/ui/text/input/c1;->l:Landroidx/compose/ui/text/input/f;

    .line 16
    new-instance p1, Landroidx/compose/runtime/collection/d;

    const/16 p2, 0x10

    new-array p2, p2, [Landroidx/compose/ui/text/input/c1$a;

    const/4 p3, 0x0

    invoke-direct {p1, p2, p3}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 17
    iput-object p1, p0, Landroidx/compose/ui/text/input/c1;->m:Landroidx/compose/runtime/collection/d;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;Landroidx/compose/ui/input/pointer/i;Landroidx/compose/ui/text/input/x;Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    .line 18
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object p4

    .line 19
    new-instance p5, Landroidx/compose/ui/text/input/d1;

    invoke-direct {p5, p4}, Landroidx/compose/ui/text/input/d1;-><init>(Landroid/view/Choreographer;)V

    move-object p4, p5

    .line 20
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/text/input/c1;-><init>(Landroid/view/View;Landroidx/compose/ui/input/pointer/i;Landroidx/compose/ui/text/input/x;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public static synthetic i(Landroidx/compose/ui/text/input/c1;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/text/input/c1;->x(Landroidx/compose/ui/text/input/c1;)V

    .line 4
    return-void
.end method

.method public static final synthetic j(Landroidx/compose/ui/text/input/c1;)Landroid/view/inputmethod/BaseInputConnection;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/text/input/c1;->p()Landroid/view/inputmethod/BaseInputConnection;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic k(Landroidx/compose/ui/text/input/c1;)Landroidx/compose/ui/text/input/f;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/text/input/c1;->l:Landroidx/compose/ui/text/input/f;

    .line 3
    return-object p0
.end method

.method public static final synthetic l(Landroidx/compose/ui/text/input/c1;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/text/input/c1;->i:Ljava/util/List;

    .line 3
    return-object p0
.end method

.method public static final synthetic m(Landroidx/compose/ui/text/input/c1;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/text/input/c1;->e:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object p0
.end method

.method public static final synthetic n(Landroidx/compose/ui/text/input/c1;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/text/input/c1;->f:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object p0
.end method

.method private final p()Landroid/view/inputmethod/BaseInputConnection;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->j:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/inputmethod/BaseInputConnection;

    .line 9
    return-object v0
.end method

.method private final t()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->a:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->isFocused()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->a:Landroid/view/View;

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    invoke-virtual {v0}, Landroid/view/View;->onCheckIsTextEditor()Z

    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x1

    .line 26
    if-ne v0, v1, :cond_0

    .line 28
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->m:Landroidx/compose/runtime/collection/d;

    .line 30
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 33
    return-void

    .line 34
    :cond_0
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 36
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 39
    new-instance v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 41
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 44
    iget-object v2, p0, Landroidx/compose/ui/text/input/c1;->m:Landroidx/compose/runtime/collection/d;

    .line 46
    iget-object v3, v2, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 48
    invoke-virtual {v2}, Landroidx/compose/runtime/collection/d;->J()I

    .line 51
    move-result v2

    .line 52
    const/4 v4, 0x0

    .line 53
    :goto_0
    if-ge v4, v2, :cond_1

    .line 55
    aget-object v5, v3, v4

    .line 57
    check-cast v5, Landroidx/compose/ui/text/input/c1$a;

    .line 59
    invoke-static {v5, v0, v1}, Landroidx/compose/ui/text/input/c1;->u(Landroidx/compose/ui/text/input/c1$a;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;)V

    .line 62
    add-int/lit8 v4, v4, 0x1

    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object v2, p0, Landroidx/compose/ui/text/input/c1;->m:Landroidx/compose/runtime/collection/d;

    .line 67
    invoke-virtual {v2}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 70
    iget-object v2, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 72
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 74
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_2

    .line 80
    invoke-direct {p0}, Landroidx/compose/ui/text/input/c1;->v()V

    .line 83
    :cond_2
    iget-object v1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 85
    check-cast v1, Ljava/lang/Boolean;

    .line 87
    if-eqz v1, :cond_3

    .line 89
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 92
    move-result v1

    .line 93
    invoke-direct {p0, v1}, Landroidx/compose/ui/text/input/c1;->y(Z)V

    .line 96
    :cond_3
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 98
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 100
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_4

    .line 106
    invoke-direct {p0}, Landroidx/compose/ui/text/input/c1;->v()V

    .line 109
    :cond_4
    return-void
.end method

.method private static final u(Landroidx/compose/ui/text/input/c1$a;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/input/c1$a;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/input/c1$b;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_5

    .line 12
    const/4 v2, 0x2

    .line 13
    if-eq v0, v2, :cond_4

    .line 15
    const/4 v2, 0x3

    .line 16
    if-eq v0, v2, :cond_1

    .line 18
    const/4 v2, 0x4

    .line 19
    if-ne v0, v2, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 24
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 27
    throw p0

    .line 28
    :cond_1
    :goto_0
    iget-object p1, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 30
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 32
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_3

    .line 38
    sget-object p1, Landroidx/compose/ui/text/input/c1$a;->ShowKeyboard:Landroidx/compose/ui/text/input/c1$a;

    .line 40
    if-ne p0, p1, :cond_2

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    const/4 v1, 0x0

    .line 44
    :goto_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 47
    move-result-object p0

    .line 48
    iput-object p0, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 50
    :cond_3
    return-void

    .line 51
    :cond_4
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 53
    iput-object p0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 55
    iput-object p0, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 57
    return-void

    .line 58
    :cond_5
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 60
    iput-object p0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 62
    iput-object p0, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 64
    return-void
.end method

.method private final v()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->b:Landroidx/compose/ui/text/input/x;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/text/input/x;->b()V

    .line 6
    return-void
.end method

.method private final w(Landroidx/compose/ui/text/input/c1$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->m:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object p1, p0, Landroidx/compose/ui/text/input/c1;->n:Ljava/lang/Runnable;

    .line 8
    if-nez p1, :cond_0

    .line 10
    new-instance p1, Landroidx/compose/ui/text/input/b1;

    .line 12
    invoke-direct {p1, p0}, Landroidx/compose/ui/text/input/b1;-><init>(Landroidx/compose/ui/text/input/c1;)V

    .line 15
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->c:Ljava/util/concurrent/Executor;

    .line 17
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 20
    iput-object p1, p0, Landroidx/compose/ui/text/input/c1;->n:Ljava/lang/Runnable;

    .line 22
    :cond_0
    return-void
.end method

.method private static final x(Landroidx/compose/ui/text/input/c1;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/ui/text/input/c1;->n:Ljava/lang/Runnable;

    .line 4
    invoke-direct {p0}, Landroidx/compose/ui/text/input/c1;->t()V

    .line 7
    return-void
.end method

.method private final y(Z)V
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Landroidx/compose/ui/text/input/c1;->b:Landroidx/compose/ui/text/input/x;

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/text/input/x;->f()V

    .line 8
    return-void

    .line 9
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/text/input/c1;->b:Landroidx/compose/ui/text/input/x;

    .line 11
    invoke-interface {p1}, Landroidx/compose/ui/text/input/x;->c()V

    .line 14
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/text/input/c1;->d:Z

    .line 4
    sget-object v0, Landroidx/compose/ui/text/input/c1$g;->b:Landroidx/compose/ui/text/input/c1$g;

    .line 6
    iput-object v0, p0, Landroidx/compose/ui/text/input/c1;->e:Lkotlin/jvm/functions/Function1;

    .line 8
    sget-object v0, Landroidx/compose/ui/text/input/c1$h;->b:Landroidx/compose/ui/text/input/c1$h;

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/text/input/c1;->f:Lkotlin/jvm/functions/Function1;

    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Landroidx/compose/ui/text/input/c1;->k:Landroid/graphics/Rect;

    .line 15
    sget-object v0, Landroidx/compose/ui/text/input/c1$a;->StopInput:Landroidx/compose/ui/text/input/c1$a;

    .line 17
    invoke-direct {p0, v0}, Landroidx/compose/ui/text/input/c1;->w(Landroidx/compose/ui/text/input/c1$a;)V

    .line 20
    return-void
.end method

.method public b(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/y0;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->g:Landroidx/compose/ui/text/input/y0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 10
    move-result-wide v2

    .line 11
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->g:Landroidx/compose/ui/text/input/y0;

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->k()Landroidx/compose/ui/text/t4;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->k()Landroidx/compose/ui/text/t4;

    .line 27
    move-result-object v2

    .line 28
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v0, v1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 38
    :goto_1
    iput-object p2, p0, Landroidx/compose/ui/text/input/c1;->g:Landroidx/compose/ui/text/input/y0;

    .line 40
    iget-object v2, p0, Landroidx/compose/ui/text/input/c1;->i:Ljava/util/List;

    .line 42
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 45
    move-result v2

    .line 46
    move v3, v1

    .line 47
    :goto_2
    if-ge v3, v2, :cond_3

    .line 49
    iget-object v4, p0, Landroidx/compose/ui/text/input/c1;->i:Ljava/util/List;

    .line 51
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    move-result-object v4

    .line 55
    check-cast v4, Ljava/lang/ref/WeakReference;

    .line 57
    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 60
    move-result-object v4

    .line 61
    check-cast v4, Landroidx/compose/ui/text/input/r0;

    .line 63
    if-eqz v4, :cond_2

    .line 65
    invoke-virtual {v4, p2}, Landroidx/compose/ui/text/input/r0;->k(Landroidx/compose/ui/text/input/y0;)V

    .line 68
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 70
    goto :goto_2

    .line 71
    :cond_3
    iget-object v2, p0, Landroidx/compose/ui/text/input/c1;->l:Landroidx/compose/ui/text/input/f;

    .line 73
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/f;->a()V

    .line 76
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_6

    .line 82
    if-eqz v0, :cond_a

    .line 84
    iget-object p1, p0, Landroidx/compose/ui/text/input/c1;->b:Landroidx/compose/ui/text/input/x;

    .line 86
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 89
    move-result-wide v0

    .line 90
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 93
    move-result v0

    .line 94
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 97
    move-result-wide v1

    .line 98
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 101
    move-result p2

    .line 102
    iget-object v1, p0, Landroidx/compose/ui/text/input/c1;->g:Landroidx/compose/ui/text/input/y0;

    .line 104
    invoke-virtual {v1}, Landroidx/compose/ui/text/input/y0;->k()Landroidx/compose/ui/text/t4;

    .line 107
    move-result-object v1

    .line 108
    const/4 v2, -0x1

    .line 109
    if-eqz v1, :cond_4

    .line 111
    invoke-virtual {v1}, Landroidx/compose/ui/text/t4;->r()J

    .line 114
    move-result-wide v3

    .line 115
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 118
    move-result v1

    .line 119
    goto :goto_3

    .line 120
    :cond_4
    move v1, v2

    .line 121
    :goto_3
    iget-object v3, p0, Landroidx/compose/ui/text/input/c1;->g:Landroidx/compose/ui/text/input/y0;

    .line 123
    invoke-virtual {v3}, Landroidx/compose/ui/text/input/y0;->k()Landroidx/compose/ui/text/t4;

    .line 126
    move-result-object v3

    .line 127
    if-eqz v3, :cond_5

    .line 129
    invoke-virtual {v3}, Landroidx/compose/ui/text/t4;->r()J

    .line 132
    move-result-wide v2

    .line 133
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 136
    move-result v2

    .line 137
    :cond_5
    invoke-interface {p1, v0, p2, v1, v2}, Landroidx/compose/ui/text/input/x;->a(IIII)V

    .line 140
    return-void

    .line 141
    :cond_6
    if-eqz p1, :cond_8

    .line 143
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 150
    move-result-object v2

    .line 151
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_7

    .line 157
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 160
    move-result-wide v2

    .line 161
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 164
    move-result-wide v4

    .line 165
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 168
    move-result v0

    .line 169
    if-eqz v0, :cond_8

    .line 171
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->k()Landroidx/compose/ui/text/t4;

    .line 174
    move-result-object p1

    .line 175
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->k()Landroidx/compose/ui/text/t4;

    .line 178
    move-result-object p2

    .line 179
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 182
    move-result p1

    .line 183
    if-nez p1, :cond_8

    .line 185
    :cond_7
    invoke-direct {p0}, Landroidx/compose/ui/text/input/c1;->v()V

    .line 188
    return-void

    .line 189
    :cond_8
    iget-object p1, p0, Landroidx/compose/ui/text/input/c1;->i:Ljava/util/List;

    .line 191
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 194
    move-result p1

    .line 195
    :goto_4
    if-ge v1, p1, :cond_a

    .line 197
    iget-object p2, p0, Landroidx/compose/ui/text/input/c1;->i:Ljava/util/List;

    .line 199
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 202
    move-result-object p2

    .line 203
    check-cast p2, Ljava/lang/ref/WeakReference;

    .line 205
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 208
    move-result-object p2

    .line 209
    check-cast p2, Landroidx/compose/ui/text/input/r0;

    .line 211
    if-eqz p2, :cond_9

    .line 213
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->g:Landroidx/compose/ui/text/input/y0;

    .line 215
    iget-object v2, p0, Landroidx/compose/ui/text/input/c1;->b:Landroidx/compose/ui/text/input/x;

    .line 217
    invoke-virtual {p2, v0, v2}, Landroidx/compose/ui/text/input/r0;->l(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/x;)V

    .line 220
    :cond_9
    add-int/lit8 v1, v1, 0x1

    .line 222
    goto :goto_4

    .line 223
    :cond_a
    return-void
.end method

.method public c(Lo0/j;)V
    .locals 4
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "This method should not be called, used BringIntoViewRequester instead."
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 3
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 6
    move-result v1

    .line 7
    invoke-static {v1}, Lkotlin/math/MathKt;->L0(F)I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 14
    move-result v2

    .line 15
    invoke-static {v2}, Lkotlin/math/MathKt;->L0(F)I

    .line 18
    move-result v2

    .line 19
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 22
    move-result v3

    .line 23
    invoke-static {v3}, Lkotlin/math/MathKt;->L0(F)I

    .line 26
    move-result v3

    .line 27
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 30
    move-result p1

    .line 31
    invoke-static {p1}, Lkotlin/math/MathKt;->L0(F)I

    .line 34
    move-result p1

    .line 35
    invoke-direct {v0, v1, v2, v3, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 38
    iput-object v0, p0, Landroidx/compose/ui/text/input/c1;->k:Landroid/graphics/Rect;

    .line 40
    iget-object p1, p0, Landroidx/compose/ui/text/input/c1;->i:Ljava/util/List;

    .line 42
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_0

    .line 48
    iget-object p1, p0, Landroidx/compose/ui/text/input/c1;->k:Landroid/graphics/Rect;

    .line 50
    if-eqz p1, :cond_0

    .line 52
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->a:Landroid/view/View;

    .line 54
    new-instance v1, Landroid/graphics/Rect;

    .line 56
    invoke-direct {v1, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 59
    invoke-virtual {v0, v1}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    .line 62
    :cond_0
    return-void
.end method

.method public d()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/input/c1$a;->StartInput:Landroidx/compose/ui/text/input/c1$a;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/ui/text/input/c1;->w(Landroidx/compose/ui/text/input/c1$a;)V

    .line 6
    return-void
.end method

.method public e()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/input/c1$a;->HideKeyboard:Landroidx/compose/ui/text/input/c1$a;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/ui/text/input/c1;->w(Landroidx/compose/ui/text/input/c1$a;)V

    .line 6
    return-void
.end method

.method public f()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/input/c1$a;->ShowKeyboard:Landroidx/compose/ui/text/input/c1$a;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/ui/text/input/c1;->w(Landroidx/compose/ui/text/input/c1$a;)V

    .line 6
    return-void
.end method

.method public g(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lkotlin/jvm/functions/Function1;Lo0/j;Lo0/j;)V
    .locals 7
    .param p1    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/input/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/input/y0;",
            "Landroidx/compose/ui/text/input/m0;",
            "Landroidx/compose/ui/text/m4;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/v3;",
            "Lkotlin/Unit;",
            ">;",
            "Lo0/j;",
            "Lo0/j;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->l:Landroidx/compose/ui/text/input/f;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move-object v6, p6

    .line 9
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/ui/text/input/f;->d(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lkotlin/jvm/functions/Function1;Lo0/j;Lo0/j;)V

    .line 12
    return-void
.end method

.method public h(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/input/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/input/y0;",
            "Landroidx/compose/ui/text/input/u;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/text/input/j;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/input/t;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/text/input/c1;->d:Z

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/text/input/c1;->g:Landroidx/compose/ui/text/input/y0;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/text/input/c1;->h:Landroidx/compose/ui/text/input/u;

    .line 8
    iput-object p3, p0, Landroidx/compose/ui/text/input/c1;->e:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/compose/ui/text/input/c1;->f:Lkotlin/jvm/functions/Function1;

    .line 12
    sget-object p1, Landroidx/compose/ui/text/input/c1$a;->StartInput:Landroidx/compose/ui/text/input/c1$a;

    .line 14
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/input/c1;->w(Landroidx/compose/ui/text/input/c1$a;)V

    .line 17
    return-void
.end method

.method public final o(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;
    .locals 3
    .param p1    # Landroid/view/inputmethod/EditorInfo;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/input/c1;->d:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->h:Landroidx/compose/ui/text/input/u;

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/text/input/c1;->g:Landroidx/compose/ui/text/input/y0;

    .line 11
    invoke-static {p1, v0, v1}, Landroidx/compose/ui/text/input/f1;->h(Landroid/view/inputmethod/EditorInfo;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/text/input/y0;)V

    .line 14
    invoke-static {p1}, Landroidx/compose/ui/text/input/f1;->c(Landroid/view/inputmethod/EditorInfo;)V

    .line 17
    iget-object p1, p0, Landroidx/compose/ui/text/input/c1;->g:Landroidx/compose/ui/text/input/y0;

    .line 19
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->h:Landroidx/compose/ui/text/input/u;

    .line 21
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/u;->h()Z

    .line 24
    move-result v0

    .line 25
    new-instance v1, Landroidx/compose/ui/text/input/c1$d;

    .line 27
    invoke-direct {v1, p0}, Landroidx/compose/ui/text/input/c1$d;-><init>(Landroidx/compose/ui/text/input/c1;)V

    .line 30
    new-instance v2, Landroidx/compose/ui/text/input/r0;

    .line 32
    invoke-direct {v2, p1, v1, v0}, Landroidx/compose/ui/text/input/r0;-><init>(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/v;Z)V

    .line 35
    iget-object p1, p0, Landroidx/compose/ui/text/input/c1;->i:Ljava/util/List;

    .line 37
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 39
    invoke-direct {v0, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 42
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    return-object v2
.end method

.method public final q()Landroidx/compose/ui/text/input/y0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->g:Landroidx/compose/ui/text/input/y0;

    .line 3
    return-object v0
.end method

.method public final r()Landroid/view/View;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/input/c1;->a:Landroid/view/View;

    .line 3
    return-object v0
.end method

.method public final s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/input/c1;->d:Z

    .line 3
    return v0
.end method

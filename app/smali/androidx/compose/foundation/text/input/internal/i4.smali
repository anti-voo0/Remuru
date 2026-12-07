.class public final Landroidx/compose/foundation/text/input/internal/i4;
.super Ljava/lang/Object;
.source "LegacyPlatformTextInputServiceAdapter.android.kt"

# interfaces
.implements Landroidx/compose/ui/platform/e3;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJU\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00062\u0008\u0010 \u001a\u0004\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\"\u0010#J\u0015\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$\u00a2\u0006\u0004\u0008&\u0010\'J5\u0010/\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020$\u00a2\u0006\u0004\u0008/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00106R(\u0010\u0016\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R\"\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008C\u0010DR$\u0010J\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008F\u0010G\u001a\u0004\u0008H\u0010IR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR\"\u0010Q\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001d0N0M8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008O\u0010PR\u001b\u0010V\u001a\u00020R8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010S\u001a\u0004\u0008T\u0010UR$\u0010]\u001a\u0004\u0018\u00010W8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008T\u0010X\u001a\u0004\u0008Y\u0010Z\"\u0004\u0008[\u0010\\R\u0014\u0010`\u001a\u00020^8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Y\u0010_\u00a8\u0006a"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/i4;",
        "Landroidx/compose/ui/platform/e3;",
        "Landroid/view/View;",
        "view",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/v3;",
        "",
        "localToScreen",
        "Landroidx/compose/foundation/text/input/internal/t3;",
        "inputMethodManager",
        "<init>",
        "(Landroid/view/View;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/t3;)V",
        "s",
        "()V",
        "Landroidx/compose/ui/text/input/y0;",
        "value",
        "Landroidx/compose/foundation/text/input/internal/d4$a;",
        "textInputNode",
        "Landroidx/compose/ui/text/input/u;",
        "imeOptions",
        "",
        "Landroidx/compose/ui/text/input/j;",
        "onEditCommand",
        "Landroidx/compose/ui/text/input/t;",
        "onImeActionPerformed",
        "u",
        "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/input/internal/d4$a;Landroidx/compose/ui/text/input/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V",
        "Landroid/view/inputmethod/EditorInfo;",
        "outAttributes",
        "Landroidx/compose/foundation/text/input/internal/s4;",
        "k",
        "(Landroid/view/inputmethod/EditorInfo;)Landroidx/compose/foundation/text/input/internal/s4;",
        "oldValue",
        "newValue",
        "v",
        "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/y0;)V",
        "Lo0/j;",
        "rect",
        "p",
        "(Lo0/j;)V",
        "textFieldValue",
        "Landroidx/compose/ui/text/input/m0;",
        "offsetMapping",
        "Landroidx/compose/ui/text/m4;",
        "textLayoutResult",
        "innerTextFieldBounds",
        "decorationBoxBounds",
        "w",
        "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lo0/j;Lo0/j;)V",
        "a",
        "Landroid/view/View;",
        "o",
        "()Landroid/view/View;",
        "b",
        "Landroidx/compose/foundation/text/input/internal/t3;",
        "c",
        "Lkotlin/jvm/functions/Function1;",
        "d",
        "Landroidx/compose/foundation/text/s5;",
        "e",
        "Landroidx/compose/foundation/text/s5;",
        "legacyTextFieldState",
        "Landroidx/compose/foundation/text/selection/s4;",
        "f",
        "Landroidx/compose/foundation/text/selection/s4;",
        "textFieldSelectionManager",
        "Landroidx/compose/ui/platform/l5;",
        "g",
        "Landroidx/compose/ui/platform/l5;",
        "viewConfiguration",
        "h",
        "Landroidx/compose/ui/text/input/y0;",
        "n",
        "()Landroidx/compose/ui/text/input/y0;",
        "state",
        "i",
        "Landroidx/compose/ui/text/input/u;",
        "",
        "Ljava/lang/ref/WeakReference;",
        "j",
        "Ljava/util/List;",
        "ics",
        "Landroid/view/inputmethod/BaseInputConnection;",
        "Lkotlin/Lazy;",
        "l",
        "()Landroid/view/inputmethod/BaseInputConnection;",
        "baseInputConnection",
        "Landroid/graphics/Rect;",
        "Landroid/graphics/Rect;",
        "m",
        "()Landroid/graphics/Rect;",
        "t",
        "(Landroid/graphics/Rect;)V",
        "focusedRect",
        "Landroidx/compose/foundation/text/input/internal/c4;",
        "Landroidx/compose/foundation/text/input/internal/c4;",
        "cursorAnchorInfoController",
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


# static fields
.field public static final n:I = 0x8


# instance fields
.field private final a:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/foundation/text/input/internal/t3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Lkotlin/jvm/functions/Function1;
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

.field private d:Lkotlin/jvm/functions/Function1;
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

.field private e:Landroidx/compose/foundation/text/s5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Landroidx/compose/foundation/text/selection/s4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Landroidx/compose/ui/platform/l5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Landroidx/compose/ui/text/input/y0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Landroidx/compose/ui/text/input/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/compose/foundation/text/input/internal/s4;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private l:Landroid/graphics/Rect;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final m:Landroidx/compose/foundation/text/input/internal/c4;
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

.method public constructor <init>(Landroid/view/View;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/t3;)V
    .locals 7
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/t3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/v3;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/text/input/internal/t3;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->a:Landroid/view/View;

    .line 6
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/i4;->b:Landroidx/compose/foundation/text/input/internal/t3;

    .line 8
    new-instance p1, Landroidx/compose/foundation/text/input/internal/f4;

    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 13
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->c:Lkotlin/jvm/functions/Function1;

    .line 15
    new-instance p1, Landroidx/compose/foundation/text/input/internal/g4;

    .line 17
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 20
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->d:Lkotlin/jvm/functions/Function1;

    .line 22
    new-instance v0, Landroidx/compose/ui/text/input/y0;

    .line 24
    sget-object p1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 32
    move-result-wide v2

    .line 33
    const/4 v5, 0x4

    .line 34
    const/4 v6, 0x0

    .line 35
    const-string v1, ""

    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/input/y0;-><init>(Ljava/lang/String;JLandroidx/compose/ui/text/t4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 41
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->h:Landroidx/compose/ui/text/input/y0;

    .line 43
    sget-object p1, Landroidx/compose/ui/text/input/u;->h:Landroidx/compose/ui/text/input/u$a;

    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Landroidx/compose/ui/text/input/u;->a()Landroidx/compose/ui/text/input/u;

    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->i:Landroidx/compose/ui/text/input/u;

    .line 54
    new-instance p1, Ljava/util/ArrayList;

    .line 56
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 59
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->j:Ljava/util/List;

    .line 61
    sget-object p1, Lkotlin/LazyThreadSafetyMode;->NONE:Lkotlin/LazyThreadSafetyMode;

    .line 63
    new-instance v0, Landroidx/compose/foundation/text/input/internal/h4;

    .line 65
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/h4;-><init>(Landroidx/compose/foundation/text/input/internal/i4;)V

    .line 68
    invoke-static {p1, v0}, Lkotlin/LazyKt;->b(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->k:Lkotlin/Lazy;

    .line 74
    new-instance p1, Landroidx/compose/foundation/text/input/internal/c4;

    .line 76
    invoke-direct {p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/c4;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/t3;)V

    .line 79
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->m:Landroidx/compose/foundation/text/input/internal/c4;

    .line 81
    return-void
.end method

.method public static synthetic b(Landroidx/compose/foundation/text/input/internal/i4;)Landroid/view/inputmethod/BaseInputConnection;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/i4;->j(Landroidx/compose/foundation/text/input/internal/i4;)Landroid/view/inputmethod/BaseInputConnection;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Landroidx/compose/ui/text/input/t;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static d(Ljava/util/List;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/foundation/text/input/internal/i4;)Landroid/view/inputmethod/BaseInputConnection;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/i4;->l()Landroid/view/inputmethod/BaseInputConnection;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/foundation/text/input/internal/i4;)Landroidx/compose/foundation/text/input/internal/c4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/i4;->m:Landroidx/compose/foundation/text/input/internal/c4;

    .line 3
    return-object p0
.end method

.method public static final synthetic g(Landroidx/compose/foundation/text/input/internal/i4;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/i4;->j:Ljava/util/List;

    .line 3
    return-object p0
.end method

.method public static final synthetic h(Landroidx/compose/foundation/text/input/internal/i4;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/i4;->c:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object p0
.end method

.method public static final synthetic i(Landroidx/compose/foundation/text/input/internal/i4;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/i4;->d:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object p0
.end method

.method private static final j(Landroidx/compose/foundation/text/input/internal/i4;)Landroid/view/inputmethod/BaseInputConnection;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroid/view/inputmethod/BaseInputConnection;

    .line 3
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/i4;->a:Landroid/view/View;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p0, v1}, Landroid/view/inputmethod/BaseInputConnection;-><init>(Landroid/view/View;Z)V

    .line 9
    return-object v0
.end method

.method private final l()Landroid/view/inputmethod/BaseInputConnection;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->k:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/inputmethod/BaseInputConnection;

    .line 9
    return-object v0
.end method

.method private static final q(Ljava/util/List;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final r(Landroidx/compose/ui/text/input/t;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private final s()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->b:Landroidx/compose/foundation/text/input/internal/t3;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/text/input/internal/t3;->b()V

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/i4;->k(Landroid/view/inputmethod/EditorInfo;)Landroidx/compose/foundation/text/input/internal/s4;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public k(Landroid/view/inputmethod/EditorInfo;)Landroidx/compose/foundation/text/input/internal/s4;
    .locals 9
    .param p1    # Landroid/view/inputmethod/EditorInfo;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->h:Landroidx/compose/ui/text/input/y0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 6
    move-result-object v2

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->h:Landroidx/compose/ui/text/input/y0;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 12
    move-result-wide v3

    .line 13
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/i4;->i:Landroidx/compose/ui/text/input/u;

    .line 15
    const/16 v7, 0x8

    .line 17
    const/4 v8, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    move-object v1, p1

    .line 20
    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/text/input/internal/v1;->c(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLandroidx/compose/ui/text/input/u;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 23
    invoke-static {v1}, Landroidx/compose/foundation/text/input/internal/e4;->a(Landroid/view/inputmethod/EditorInfo;)V

    .line 26
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/i4;->h:Landroidx/compose/ui/text/input/y0;

    .line 28
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->i:Landroidx/compose/ui/text/input/u;

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/u;->h()Z

    .line 33
    move-result v3

    .line 34
    new-instance v2, Landroidx/compose/foundation/text/input/internal/i4$a;

    .line 36
    invoke-direct {v2, p0}, Landroidx/compose/foundation/text/input/internal/i4$a;-><init>(Landroidx/compose/foundation/text/input/internal/i4;)V

    .line 39
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/i4;->e:Landroidx/compose/foundation/text/s5;

    .line 41
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/i4;->f:Landroidx/compose/foundation/text/selection/s4;

    .line 43
    iget-object v6, p0, Landroidx/compose/foundation/text/input/internal/i4;->g:Landroidx/compose/ui/platform/l5;

    .line 45
    new-instance v0, Landroidx/compose/foundation/text/input/internal/s4;

    .line 47
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/s4;-><init>(Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/input/internal/s3;ZLandroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/platform/l5;)V

    .line 50
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->j:Ljava/util/List;

    .line 52
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 54
    invoke-direct {v1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 57
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 60
    return-object v0
.end method

.method public final m()Landroid/graphics/Rect;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->l:Landroid/graphics/Rect;

    .line 3
    return-object v0
.end method

.method public final n()Landroidx/compose/ui/text/input/y0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->h:Landroidx/compose/ui/text/input/y0;

    .line 3
    return-object v0
.end method

.method public final o()Landroid/view/View;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->a:Landroid/view/View;

    .line 3
    return-object v0
.end method

.method public final p(Lo0/j;)V
    .locals 4
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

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
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->l:Landroid/graphics/Rect;

    .line 40
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->j:Ljava/util/List;

    .line 42
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_0

    .line 48
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->l:Landroid/graphics/Rect;

    .line 50
    if-eqz p1, :cond_0

    .line 52
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->a:Landroid/view/View;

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

.method public final t(Landroid/graphics/Rect;)V
    .locals 0
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->l:Landroid/graphics/Rect;

    .line 3
    return-void
.end method

.method public final u(Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/input/internal/d4$a;Landroidx/compose/ui/text/input/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/d4$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/input/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/input/y0;",
            "Landroidx/compose/foundation/text/input/internal/d4$a;",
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
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->h:Landroidx/compose/ui/text/input/y0;

    .line 3
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/i4;->i:Landroidx/compose/ui/text/input/u;

    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/i4;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/text/input/internal/i4;->d:Lkotlin/jvm/functions/Function1;

    .line 9
    const/4 p1, 0x0

    .line 10
    if-eqz p2, :cond_0

    .line 12
    invoke-interface {p2}, Landroidx/compose/foundation/text/input/internal/d4$a;->Q5()Landroidx/compose/foundation/text/s5;

    .line 15
    move-result-object p3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object p3, p1

    .line 18
    :goto_0
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/i4;->e:Landroidx/compose/foundation/text/s5;

    .line 20
    if-eqz p2, :cond_1

    .line 22
    invoke-interface {p2}, Landroidx/compose/foundation/text/input/internal/d4$a;->r4()Landroidx/compose/foundation/text/selection/s4;

    .line 25
    move-result-object p3

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move-object p3, p1

    .line 28
    :goto_1
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/i4;->f:Landroidx/compose/foundation/text/selection/s4;

    .line 30
    if-eqz p2, :cond_2

    .line 32
    invoke-interface {p2}, Landroidx/compose/foundation/text/input/internal/d4$a;->c()Landroidx/compose/ui/platform/l5;

    .line 35
    move-result-object p1

    .line 36
    :cond_2
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->g:Landroidx/compose/ui/platform/l5;

    .line 38
    return-void
.end method

.method public final v(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/y0;)V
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
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->h:Landroidx/compose/ui/text/input/y0;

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
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->h:Landroidx/compose/ui/text/input/y0;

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
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/i4;->h:Landroidx/compose/ui/text/input/y0;

    .line 40
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/i4;->j:Ljava/util/List;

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
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/i4;->j:Ljava/util/List;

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
    check-cast v4, Landroidx/compose/foundation/text/input/internal/s4;

    .line 63
    if-eqz v4, :cond_2

    .line 65
    invoke-virtual {v4, p2}, Landroidx/compose/foundation/text/input/internal/s4;->p(Landroidx/compose/ui/text/input/y0;)V

    .line 68
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 70
    goto :goto_2

    .line 71
    :cond_3
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/i4;->m:Landroidx/compose/foundation/text/input/internal/c4;

    .line 73
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/c4;->a()V

    .line 76
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_6

    .line 82
    if-eqz v0, :cond_a

    .line 84
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->b:Landroidx/compose/foundation/text/input/internal/t3;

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
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/i4;->h:Landroidx/compose/ui/text/input/y0;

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
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/i4;->h:Landroidx/compose/ui/text/input/y0;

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
    invoke-interface {p1, v0, p2, v1, v2}, Landroidx/compose/foundation/text/input/internal/t3;->a(IIII)V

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
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/i4;->s()V

    .line 188
    return-void

    .line 189
    :cond_8
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/i4;->j:Ljava/util/List;

    .line 191
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 194
    move-result p1

    .line 195
    :goto_4
    if-ge v1, p1, :cond_a

    .line 197
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/i4;->j:Ljava/util/List;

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
    check-cast p2, Landroidx/compose/foundation/text/input/internal/s4;

    .line 211
    if-eqz p2, :cond_9

    .line 213
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->h:Landroidx/compose/ui/text/input/y0;

    .line 215
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/i4;->b:Landroidx/compose/foundation/text/input/internal/t3;

    .line 217
    invoke-virtual {p2, v0, v2}, Landroidx/compose/foundation/text/input/internal/s4;->q(Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/input/internal/t3;)V

    .line 220
    :cond_9
    add-int/lit8 v1, v1, 0x1

    .line 222
    goto :goto_4

    .line 223
    :cond_a
    return-void
.end method

.method public final w(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lo0/j;Lo0/j;)V
    .locals 6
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
    .param p4    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/i4;->m:Landroidx/compose/foundation/text/input/internal/c4;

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
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/c4;->d(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lo0/j;Lo0/j;)V

    .line 11
    return-void
.end method

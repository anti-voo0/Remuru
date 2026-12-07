.class final Landroidx/compose/ui/window/k;
.super Landroidx/compose/ui/platform/AbstractComposeView;
.source "AndroidDialog.android.kt"

# interfaces
.implements Landroidx/compose/ui/window/m;
.implements Landroidx/core/view/d1;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,831:1\n481#1,12:837\n85#2:832\n117#2,2:833\n105#3:835\n105#3:836\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout\n*L\n475#1:837,12\n302#1:832\n302#1:833,2\n386#1:835\n387#1:836\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u001b\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000c\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0080\u0001\u0010\u0018\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u00028\u00002`\u0010\u0017\u001a\\\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u0011\u0012\u0008\u0008\u0012\u0012\u0004\u0008\u0008(\u0013\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u0011\u0012\u0008\u0008\u0012\u0012\u0004\u0008\u0008(\u0014\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u0011\u0012\u0008\u0008\u0012\u0012\u0004\u0008\u0008(\u0015\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u0011\u0012\u0008\u0008\u0012\u0012\u0004\u0008\u0008(\u0016\u0012\u0004\u0012\u00028\u00000\u0010H\u0082\u0008\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\nH\u0010\u00a2\u0006\u0004\u0008\"\u0010#J7\u0010%\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0010\u00a2\u0006\u0004\u0008%\u0010&J(\u0010,\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\'2\u0011\u0010+\u001a\r\u0012\u0004\u0012\u00020\u001d0)\u00a2\u0006\u0002\u0008*\u00a2\u0006\u0004\u0008,\u0010-J\u001f\u00101\u001a\u00020/2\u0006\u0010%\u001a\u00020.2\u0006\u00100\u001a\u00020/H\u0016\u00a2\u0006\u0004\u00081\u00102J\u0015\u00105\u001a\u00020\u001a2\u0006\u00104\u001a\u000203\u00a2\u0006\u0004\u00085\u00106J\u000f\u00107\u001a\u00020\u001dH\u0017\u00a2\u0006\u0004\u00087\u00108R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<RA\u0010+\u001a\r\u0012\u0004\u0012\u00020\u001d0)\u00a2\u0006\u0002\u0008*2\u0011\u0010=\u001a\r\u0012\u0004\u0012\u00020\u001d0)\u00a2\u0006\u0002\u0008*8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010A\"\u0004\u0008B\u0010CR\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010ER\u0016\u0010H\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010ER$\u0010M\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u001a8\u0014@RX\u0094\u000e\u00a2\u0006\u000c\n\u0004\u0008J\u0010E\u001a\u0004\u0008K\u0010L\u00a8\u0006N"
    }
    d2 = {
        "Landroidx/compose/ui/window/k;",
        "Landroidx/compose/ui/platform/AbstractComposeView;",
        "Landroidx/compose/ui/window/m;",
        "Landroidx/core/view/d1;",
        "Landroid/content/Context;",
        "context",
        "Landroid/view/Window;",
        "window",
        "<init>",
        "(Landroid/content/Context;Landroid/view/Window;)V",
        "",
        "height",
        "L",
        "(Landroid/view/Window;I)I",
        "T",
        "unchangedValue",
        "Lkotlin/Function4;",
        "Lkotlin/ParameterName;",
        "name",
        "left",
        "top",
        "right",
        "bottom",
        "block",
        "M",
        "(Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)Ljava/lang/Object;",
        "",
        "usePlatformDefaultWidth",
        "decorFitsSystemWindows",
        "",
        "Q",
        "(ZZ)V",
        "widthMeasureSpec",
        "heightMeasureSpec",
        "w",
        "(II)V",
        "changed",
        "v",
        "(ZIIII)V",
        "Landroidx/compose/runtime/m0;",
        "parent",
        "Lkotlin/Function0;",
        "Landroidx/compose/runtime/q;",
        "content",
        "O",
        "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V",
        "Landroid/view/View;",
        "Landroidx/core/view/o3;",
        "insets",
        "onApplyWindowInsets",
        "(Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;",
        "Landroid/view/MotionEvent;",
        "event",
        "N",
        "(Landroid/view/MotionEvent;)Z",
        "f",
        "(Landroidx/compose/runtime/h0;I)V",
        "k",
        "Landroid/view/Window;",
        "getWindow",
        "()Landroid/view/Window;",
        "<set-?>",
        "l",
        "Landroidx/compose/runtime/e5;",
        "K",
        "()Lkotlin/jvm/functions/Function2;",
        "P",
        "(Lkotlin/jvm/functions/Function2;)V",
        "m",
        "Z",
        "n",
        "o",
        "hasCalledSetLayout",
        "value",
        "p",
        "s",
        "()Z",
        "shouldCreateCompositionOnAttachedToWindow",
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
        "SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,831:1\n481#1,12:837\n85#2:832\n117#2,2:833\n105#3:835\n105#3:836\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout\n*L\n475#1:837,12\n302#1:832\n302#1:833,2\n386#1:835\n387#1:836\n*E\n"
    }
.end annotation


# instance fields
.field private final k:Landroid/view/Window;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private m:Z

.field private n:Z

.field private o:Z

.field private p:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/view/Window;)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/Window;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v4, 0x6

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/platform/AbstractComposeView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    iput-object p2, v0, Landroidx/compose/ui/window/k;->k:Landroid/view/Window;

    .line 12
    sget-object p1, Landroidx/compose/ui/window/i;->a:Landroidx/compose/ui/window/i;

    .line 14
    invoke-virtual {p1}, Landroidx/compose/ui/window/i;->a()Lkotlin/jvm/functions/Function2;

    .line 17
    move-result-object p1

    .line 18
    const/4 p2, 0x0

    .line 19
    const/4 v1, 0x2

    .line 20
    invoke-static {p1, p2, v1, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 23
    move-result-object p1

    .line 24
    iput-object p1, v0, Landroidx/compose/ui/window/k;->l:Landroidx/compose/runtime/e5;

    .line 26
    invoke-static {p0, p0}, Landroidx/core/view/y1;->l2(Landroid/view/View;Landroidx/core/view/d1;)V

    .line 29
    new-instance p1, Landroidx/compose/ui/window/k$a;

    .line 31
    invoke-direct {p1, p0}, Landroidx/compose/ui/window/k$a;-><init>(Landroidx/compose/ui/window/k;)V

    .line 34
    invoke-static {p0, p1}, Landroidx/core/view/y1;->I2(Landroid/view/View;Landroidx/core/view/r2$b;)V

    .line 37
    return-void
.end method

.method public static final synthetic J(Landroidx/compose/ui/window/k;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/ui/window/k;->n:Z

    .line 3
    return p0
.end method

.method private final K()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/k;->l:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 9
    return-object v0
.end method

.method private final L(Landroid/view/Window;I)I
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1e

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    sget-object p2, Landroidx/compose/ui/window/d;->a:Landroidx/compose/ui/window/d;

    .line 9
    invoke-virtual {p2, p1}, Landroidx/compose/ui/window/d;->a(Landroid/view/Window;)I

    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/16 v1, 0x20

    .line 16
    if-ge v0, v1, :cond_1

    .line 18
    sget-object p2, Landroidx/compose/ui/window/f;->a:Landroidx/compose/ui/window/f;

    .line 20
    invoke-virtual {p2, p1}, Landroidx/compose/ui/window/f;->a(Landroid/view/Window;)I

    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_1
    return p2
.end method

.method private final M(Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/window/k;->n:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 14
    move-result v2

    .line 15
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 18
    move-result v2

    .line 19
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 22
    move-result v3

    .line 23
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 26
    move-result v3

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 30
    move-result v4

    .line 31
    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    .line 34
    move-result v5

    .line 35
    sub-int/2addr v4, v5

    .line 36
    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    .line 39
    move-result v4

    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 43
    move-result v5

    .line 44
    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    .line 47
    move-result v1

    .line 48
    sub-int/2addr v5, v1

    .line 49
    invoke-static {v0, v5}, Ljava/lang/Math;->max(II)I

    .line 52
    move-result v0

    .line 53
    if-nez v2, :cond_1

    .line 55
    if-nez v3, :cond_1

    .line 57
    if-nez v4, :cond_1

    .line 59
    if-nez v0, :cond_1

    .line 61
    :goto_0
    return-object p1

    .line 62
    :cond_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    move-result-object p1

    .line 66
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    move-result-object v1

    .line 70
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    move-result-object v2

    .line 74
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    move-result-object v0

    .line 78
    invoke-interface {p2, p1, v1, v2, v0}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    move-result-object p1

    .line 82
    return-object p1
.end method

.method private final P(Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/k;->l:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method


# virtual methods
.method public final N(Landroid/view/MotionEvent;)Z
    .locals 6
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 8
    move-result v0

    .line 9
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 12
    cmpg-float v0, v0, v1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-gtz v0, :cond_1

    .line 17
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 24
    move-result v0

    .line 25
    cmpg-float v0, v0, v1

    .line 27
    if-gtz v0, :cond_1

    .line 29
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 32
    move-result-object v0

    .line 33
    if-nez v0, :cond_0

    .line 35
    return v2

    .line 36
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    .line 39
    move-result v1

    .line 40
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 43
    move-result v3

    .line 44
    add-int/2addr v3, v1

    .line 45
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 48
    move-result v1

    .line 49
    add-int/2addr v1, v3

    .line 50
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 53
    move-result v4

    .line 54
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 57
    move-result v5

    .line 58
    add-int/2addr v5, v4

    .line 59
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 62
    move-result v0

    .line 63
    add-int/2addr v0, v5

    .line 64
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 67
    move-result v4

    .line 68
    invoke-static {v4}, Lkotlin/math/MathKt;->L0(F)I

    .line 71
    move-result v4

    .line 72
    if-gt v3, v4, :cond_1

    .line 74
    if-gt v4, v1, :cond_1

    .line 76
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 79
    move-result p1

    .line 80
    invoke-static {p1}, Lkotlin/math/MathKt;->L0(F)I

    .line 83
    move-result p1

    .line 84
    if-gt v5, p1, :cond_1

    .line 86
    if-gt p1, v0, :cond_1

    .line 88
    const/4 p1, 0x1

    .line 89
    return p1

    .line 90
    :cond_1
    return v2
.end method

.method public final O(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/m0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AbstractComposeView;->D(Landroidx/compose/runtime/m0;)V

    .line 4
    invoke-direct {p0, p2}, Landroidx/compose/ui/window/k;->P(Lkotlin/jvm/functions/Function2;)V

    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Landroidx/compose/ui/window/k;->p:Z

    .line 10
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->j()V

    .line 13
    return-void
.end method

.method public final Q(ZZ)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/window/k;->o:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 6
    iget-boolean v0, p0, Landroidx/compose/ui/window/k;->m:Z

    .line 8
    if-ne p1, v0, :cond_1

    .line 10
    iget-boolean v0, p0, Landroidx/compose/ui/window/k;->n:Z

    .line 12
    if-eq p2, v0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    move v0, v1

    .line 18
    :goto_1
    iput-boolean p1, p0, Landroidx/compose/ui/window/k;->m:Z

    .line 20
    iput-boolean p2, p0, Landroidx/compose/ui/window/k;->n:Z

    .line 22
    if-eqz v0, :cond_4

    .line 24
    iget-object p2, p0, Landroidx/compose/ui/window/k;->k:Landroid/view/Window;

    .line 26
    invoke-virtual {p2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 29
    move-result-object p2

    .line 30
    const/4 v0, -0x2

    .line 31
    if-eqz p1, :cond_2

    .line 33
    move p1, v0

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    const/4 p1, -0x1

    .line 36
    :goto_2
    iget p2, p2, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 38
    if-ne p1, p2, :cond_3

    .line 40
    iget-boolean p2, p0, Landroidx/compose/ui/window/k;->o:Z

    .line 42
    if-nez p2, :cond_4

    .line 44
    :cond_3
    iget-object p2, p0, Landroidx/compose/ui/window/k;->k:Landroid/view/Window;

    .line 46
    invoke-virtual {p2, p1, v0}, Landroid/view/Window;->setLayout(II)V

    .line 49
    iput-boolean v1, p0, Landroidx/compose/ui/window/k;->o:Z

    .line 51
    :cond_4
    return-void
.end method

.method public f(Landroidx/compose/runtime/h0;I)V
    .locals 5
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x5750
        key = 0x6770d814
        startOffset = 0x5729
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const v0, 0x6770d814

    .line 4
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v1, p2, 0x6

    .line 10
    const/4 v2, 0x2

    .line 11
    if-nez v1, :cond_1

    .line 13
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    const/4 v1, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v1, v2

    .line 22
    :goto_0
    or-int/2addr v1, p2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v1, p2

    .line 25
    :goto_1
    and-int/lit8 v3, v1, 0x3

    .line 27
    const/4 v4, 0x0

    .line 28
    if-eq v3, v2, :cond_2

    .line 30
    const/4 v2, 0x1

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move v2, v4

    .line 33
    :goto_2
    and-int/lit8 v3, v1, 0x1

    .line 35
    invoke-interface {p1, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_4

    .line 41
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_3

    .line 47
    const/4 v2, -0x1

    .line 48
    const-string v3, "androidx.compose.ui.window.DialogLayout.Content (AndroidDialog.android.kt:506)"

    .line 50
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 53
    :cond_3
    invoke-direct {p0}, Landroidx/compose/ui/window/k;->K()Lkotlin/jvm/functions/Function2;

    .line 56
    move-result-object v0

    .line 57
    invoke-static {v4, v0, p1}, Landroidx/compose/foundation/s0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z

    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_5

    .line 63
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 66
    goto :goto_3

    .line 67
    :cond_4
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 70
    :cond_5
    :goto_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_6

    .line 76
    new-instance v0, Landroidx/compose/ui/window/k$b;

    .line 78
    invoke-direct {v0, p0, p2}, Landroidx/compose/ui/window/k$b;-><init>(Landroidx/compose/ui/window/k;I)V

    .line 81
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 83
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 86
    :cond_6
    return-void
.end method

.method public getWindow()Landroid/view/Window;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/k;->k:Landroid/view/Window;

    .line 3
    return-object v0
.end method

.method public onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;
    .locals 5
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/core/view/o3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/compose/ui/window/k;->n:Z

    .line 3
    if-eqz p1, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 14
    move-result v1

    .line 15
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    .line 18
    move-result v1

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 22
    move-result v2

    .line 23
    invoke-static {p1, v2}, Ljava/lang/Math;->max(II)I

    .line 26
    move-result v2

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 30
    move-result v3

    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 34
    move-result v4

    .line 35
    sub-int/2addr v3, v4

    .line 36
    invoke-static {p1, v3}, Ljava/lang/Math;->max(II)I

    .line 39
    move-result v3

    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 43
    move-result v4

    .line 44
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 47
    move-result v0

    .line 48
    sub-int/2addr v4, v0

    .line 49
    invoke-static {p1, v4}, Ljava/lang/Math;->max(II)I

    .line 52
    move-result p1

    .line 53
    if-nez v1, :cond_1

    .line 55
    if-nez v2, :cond_1

    .line 57
    if-nez v3, :cond_1

    .line 59
    if-nez p1, :cond_1

    .line 61
    :goto_0
    return-object p2

    .line 62
    :cond_1
    invoke-virtual {p2, v1, v2, v3, p1}, Landroidx/core/view/o3;->x(IIII)Landroidx/core/view/o3;

    .line 65
    move-result-object p1

    .line 66
    return-object p1
.end method

.method protected s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/window/k;->p:Z

    .line 3
    return v0
.end method

.method public v(ZIIII)V
    .locals 3

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 5
    move-result-object p1

    .line 6
    if-nez p1, :cond_0

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 25
    move-result v2

    .line 26
    add-int/2addr v2, v0

    .line 27
    sub-int/2addr p4, p2

    .line 28
    sub-int/2addr p5, p3

    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 32
    move-result p2

    .line 33
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 36
    move-result p3

    .line 37
    sub-int/2addr p4, p2

    .line 38
    sub-int/2addr p4, v1

    .line 39
    sub-int/2addr p5, p3

    .line 40
    sub-int/2addr p5, v2

    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 44
    move-result v0

    .line 45
    div-int/lit8 p4, p4, 0x2

    .line 47
    add-int/2addr p4, v0

    .line 48
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 51
    move-result v0

    .line 52
    div-int/lit8 p5, p5, 0x2

    .line 54
    add-int/2addr p5, v0

    .line 55
    add-int/2addr p2, p4

    .line 56
    add-int/2addr p3, p5

    .line 57
    invoke-virtual {p1, p4, p5, p2, p3}, Landroid/view/View;->layout(IIII)V

    .line 60
    return-void
.end method

.method public w(II)V
    .locals 11

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 5
    move-result-object v1

    .line 6
    if-nez v1, :cond_0

    .line 8
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/platform/AbstractComposeView;->w(II)V

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 15
    move-result v2

    .line 16
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 19
    move-result v3

    .line 20
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 23
    move-result v4

    .line 24
    const/4 v5, -0x2

    .line 25
    const/high16 v6, -0x80000000

    .line 27
    if-ne v4, v6, :cond_2

    .line 29
    iget-boolean v7, p0, Landroidx/compose/ui/window/k;->m:Z

    .line 31
    if-nez v7, :cond_2

    .line 33
    iget-object v7, p0, Landroidx/compose/ui/window/k;->k:Landroid/view/Window;

    .line 35
    invoke-virtual {v7}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 38
    move-result-object v7

    .line 39
    iget v7, v7, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 41
    if-ne v7, v5, :cond_2

    .line 43
    iget-boolean v7, p0, Landroidx/compose/ui/window/k;->n:Z

    .line 45
    if-eqz v7, :cond_1

    .line 47
    iget-object v7, p0, Landroidx/compose/ui/window/k;->k:Landroid/view/Window;

    .line 49
    invoke-direct {p0, v7, v3}, Landroidx/compose/ui/window/k;->L(Landroid/view/Window;I)I

    .line 52
    move-result v7

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    add-int/lit8 v7, v3, 0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    move v7, v3

    .line 58
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 61
    move-result v8

    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 65
    move-result v9

    .line 66
    add-int/2addr v9, v8

    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 70
    move-result v8

    .line 71
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 74
    move-result v10

    .line 75
    add-int/2addr v10, v8

    .line 76
    sub-int v8, v2, v9

    .line 78
    if-gez v8, :cond_3

    .line 80
    move v8, v0

    .line 81
    :cond_3
    sub-int/2addr v7, v10

    .line 82
    if-gez v7, :cond_4

    .line 84
    goto :goto_1

    .line 85
    :cond_4
    move v0, v7

    .line 86
    :goto_1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 89
    move-result v7

    .line 90
    if-nez v7, :cond_5

    .line 92
    goto :goto_2

    .line 93
    :cond_5
    invoke-static {v8, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 96
    move-result p1

    .line 97
    :goto_2
    if-nez v4, :cond_6

    .line 99
    goto :goto_3

    .line 100
    :cond_6
    invoke-static {v0, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 103
    move-result p2

    .line 104
    :goto_3
    invoke-virtual {v1, p1, p2}, Landroid/view/View;->measure(II)V

    .line 107
    const/high16 p1, 0x40000000    # 2.0f

    .line 109
    if-eq v7, v6, :cond_7

    .line 111
    if-eq v7, p1, :cond_8

    .line 113
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 116
    move-result p2

    .line 117
    add-int v2, p2, v9

    .line 119
    goto :goto_4

    .line 120
    :cond_7
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 123
    move-result p2

    .line 124
    add-int/2addr p2, v9

    .line 125
    invoke-static {v2, p2}, Ljava/lang/Math;->min(II)I

    .line 128
    move-result v2

    .line 129
    :cond_8
    :goto_4
    if-eq v4, v6, :cond_a

    .line 131
    if-eq v4, p1, :cond_9

    .line 133
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 136
    move-result p1

    .line 137
    add-int/2addr p1, v10

    .line 138
    goto :goto_5

    .line 139
    :cond_9
    move p1, v3

    .line 140
    goto :goto_5

    .line 141
    :cond_a
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 144
    move-result p1

    .line 145
    add-int/2addr p1, v10

    .line 146
    invoke-static {v3, p1}, Ljava/lang/Math;->min(II)I

    .line 149
    move-result p1

    .line 150
    :goto_5
    invoke-virtual {p0, v2, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 153
    iget-boolean p1, p0, Landroidx/compose/ui/window/k;->n:Z

    .line 155
    if-nez p1, :cond_b

    .line 157
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 160
    move-result p1

    .line 161
    add-int/2addr p1, v10

    .line 162
    if-le p1, v3, :cond_b

    .line 164
    iget-object p1, p0, Landroidx/compose/ui/window/k;->k:Landroid/view/Window;

    .line 166
    invoke-virtual {p1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 169
    move-result-object p1

    .line 170
    iget p1, p1, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 172
    if-ne p1, v5, :cond_b

    .line 174
    iget-object p1, p0, Landroidx/compose/ui/window/k;->k:Landroid/view/Window;

    .line 176
    invoke-virtual {p1, v6}, Landroid/view/Window;->addFlags(I)V

    .line 179
    iget-boolean p1, p0, Landroidx/compose/ui/window/k;->m:Z

    .line 181
    if-nez p1, :cond_b

    .line 183
    iget-object p1, p0, Landroidx/compose/ui/window/k;->k:Landroid/view/Window;

    .line 185
    const/4 p2, -0x1

    .line 186
    invoke-virtual {p1, p2, p2}, Landroid/view/Window;->setLayout(II)V

    .line 189
    :cond_b
    return-void
.end method

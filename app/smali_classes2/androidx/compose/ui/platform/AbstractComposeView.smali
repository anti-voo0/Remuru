.class public abstract Landroidx/compose/ui/platform/AbstractComposeView;
.super Landroid/view/ViewGroup;
.source "ComposeView.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeView.android.kt\nandroidx/compose/ui/platform/AbstractComposeView\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,768:1\n50#2:769\n47#2:776\n47#2:777\n1#3:770\n27#4,5:771\n*S KotlinDebug\n*F\n+ 1 ComposeView.android.kt\nandroidx/compose/ui/platform/AbstractComposeView\n*L\n139#1:769\n351#1:776\n458#1:777\n339#1:771,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0010\u000b\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\'\u0018\u00002\u00020\u0001B\'\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u000cJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u000cJ\u0017\u0010\u001d\u001a\u00020\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010#\u001a\u00020\nH\'\u00a2\u0006\u0004\u0008#\u0010$J\r\u0010%\u001a\u00020\n\u00a2\u0006\u0004\u0008%\u0010\u000cJ\u0017\u0010\'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008\'\u0010(J\r\u0010)\u001a\u00020\n\u00a2\u0006\u0004\u0008)\u0010\u000cJ\u000f\u0010*\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008*\u0010\u000cJ\u001f\u0010-\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0004\u00a2\u0006\u0004\u0008-\u0010.J\u001f\u0010/\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0010\u00a2\u0006\u0004\u0008/\u0010.J7\u00106\u001a\u00020\n2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0006H\u0004\u00a2\u0006\u0004\u00086\u00107J7\u00108\u001a\u00020\n2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0006H\u0010\u00a2\u0006\u0004\u00088\u00107J\u0017\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010<\u001a\u000200H\u0016\u00a2\u0006\u0004\u0008<\u0010=J\u0017\u0010>\u001a\u00020\n2\u0006\u0010<\u001a\u000200H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u0019\u0010A\u001a\u00020\n2\u0008\u0010@\u001a\u0004\u0018\u00010\u0016H\u0016\u00a2\u0006\u0004\u0008A\u0010BJ!\u0010A\u001a\u00020\n2\u0008\u0010@\u001a\u0004\u0018\u00010\u00162\u0006\u0010C\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008A\u0010DJ)\u0010A\u001a\u00020\n2\u0008\u0010@\u001a\u0004\u0018\u00010\u00162\u0006\u0010E\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008A\u0010GJ#\u0010A\u001a\u00020\n2\u0008\u0010@\u001a\u0004\u0018\u00010\u00162\u0008\u0010I\u001a\u0004\u0018\u00010HH\u0016\u00a2\u0006\u0004\u0008A\u0010JJ+\u0010A\u001a\u00020\n2\u0008\u0010@\u001a\u0004\u0018\u00010\u00162\u0006\u0010C\u001a\u00020\u00062\u0008\u0010I\u001a\u0004\u0018\u00010HH\u0016\u00a2\u0006\u0004\u0008A\u0010KJ+\u0010L\u001a\u0002002\u0008\u0010@\u001a\u0004\u0018\u00010\u00162\u0006\u0010C\u001a\u00020\u00062\u0008\u0010I\u001a\u0004\u0018\u00010HH\u0014\u00a2\u0006\u0004\u0008L\u0010MJ3\u0010L\u001a\u0002002\u0008\u0010@\u001a\u0004\u0018\u00010\u00162\u0006\u0010C\u001a\u00020\u00062\u0008\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010N\u001a\u000200H\u0014\u00a2\u0006\u0004\u0008L\u0010OJ\u000f\u0010P\u001a\u000200H\u0016\u00a2\u0006\u0004\u0008P\u0010=R\u001e\u0010T\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010Q8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010SR(\u0010[\u001a\u0004\u0018\u00010U2\u0008\u0010V\u001a\u0004\u0018\u00010U8\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008W\u0010X\"\u0004\u0008Y\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008]\u0010^R(\u0010c\u001a\u0004\u0018\u00010\r2\u0008\u0010V\u001a\u0004\u0018\u00010\r8\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008`\u0010a\"\u0004\u0008b\u0010\u001eR4\u0010&\u001a\u0004\u0018\u00010\u00132\u0008\u0010V\u001a\u0004\u0018\u00010\u00138\u0000@@X\u0081\u000e\u00a2\u0006\u0018\n\u0004\u0008d\u0010e\u0012\u0004\u0008h\u0010\u000c\u001a\u0004\u0008f\u0010\u0015\"\u0004\u0008g\u0010(R$\u0010l\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010i8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008#\u0010j\u0012\u0004\u0008k\u0010\u000cR0\u0010q\u001a\u0002002\u0006\u0010V\u001a\u0002008\u0006@FX\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u001b\u0010m\u0012\u0004\u0008p\u0010\u000c\u001a\u0004\u0008n\u0010=\"\u0004\u0008o\u0010?R\u0016\u0010r\u001a\u0002008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010mR\u0016\u0010s\u001a\u0002008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010mR\u0018\u0010v\u001a\u000200*\u00020\r8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008t\u0010uR\u0014\u0010x\u001a\u0002008TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\u0008w\u0010=R$\u0010}\u001a\u00020y2\u0006\u0010V\u001a\u00020y8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008z\u0010{\"\u0004\u0008|\u0010;R\u0011\u0010\u007f\u001a\u0002008F\u00a2\u0006\u0006\u001a\u0004\u0008~\u0010=\u00a8\u0006\u0080\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/platform/AbstractComposeView;",
        "Landroid/view/ViewGroup;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "",
        "i",
        "()V",
        "Landroidx/compose/runtime/m0;",
        "h",
        "(Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/m0;",
        "A",
        "()Landroidx/compose/runtime/m0;",
        "m",
        "Landroidx/compose/ui/platform/l1;",
        "z",
        "()Landroidx/compose/ui/platform/l1;",
        "Landroid/view/View;",
        "contextView",
        "existingContext",
        "I",
        "(Landroid/view/View;Landroidx/compose/ui/platform/l1;)Landroidx/compose/ui/platform/l1;",
        "g",
        "parent",
        "D",
        "(Landroidx/compose/runtime/m0;)V",
        "Landroidx/compose/ui/platform/h5;",
        "strategy",
        "H",
        "(Landroidx/compose/ui/platform/h5;)V",
        "f",
        "(Landroidx/compose/runtime/h0;I)V",
        "j",
        "composeViewContext",
        "k",
        "(Landroidx/compose/ui/platform/l1;)V",
        "l",
        "onAttachedToWindow",
        "widthMeasureSpec",
        "heightMeasureSpec",
        "onMeasure",
        "(II)V",
        "w",
        "",
        "changed",
        "left",
        "top",
        "right",
        "bottom",
        "onLayout",
        "(ZIIII)V",
        "v",
        "layoutDirection",
        "onRtlPropertiesChanged",
        "(I)V",
        "isTransitionGroup",
        "()Z",
        "setTransitionGroup",
        "(Z)V",
        "child",
        "addView",
        "(Landroid/view/View;)V",
        "index",
        "(Landroid/view/View;I)V",
        "width",
        "height",
        "(Landroid/view/View;II)V",
        "Landroid/view/ViewGroup$LayoutParams;",
        "params",
        "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V",
        "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V",
        "addViewInLayout",
        "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)Z",
        "preventRequestLayout",
        "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z",
        "shouldDelayChildPressedState",
        "Ljava/lang/ref/WeakReference;",
        "a",
        "Ljava/lang/ref/WeakReference;",
        "cachedViewTreeCompositionContext",
        "Landroid/os/IBinder;",
        "value",
        "b",
        "Landroid/os/IBinder;",
        "F",
        "(Landroid/os/IBinder;)V",
        "previousAttachedWindowToken",
        "Landroidx/compose/runtime/l0;",
        "c",
        "Landroidx/compose/runtime/l0;",
        "composition",
        "d",
        "Landroidx/compose/runtime/m0;",
        "E",
        "parentContext",
        "e",
        "Landroidx/compose/ui/platform/l1;",
        "o",
        "C",
        "p",
        "Lkotlin/Function0;",
        "Lkotlin/jvm/functions/Function0;",
        "q",
        "disposeViewCompositionStrategy",
        "Z",
        "t",
        "G",
        "u",
        "showLayoutBounds",
        "creatingComposition",
        "isTransitionGroupSet",
        "x",
        "(Landroidx/compose/runtime/m0;)Z",
        "isAlive",
        "s",
        "shouldCreateCompositionOnAttachedToWindow",
        "Landroidx/compose/ui/platform/y0;",
        "n",
        "()I",
        "B",
        "autoClearFocusBehavior",
        "r",
        "hasComposition",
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
        "SMAP\nComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeView.android.kt\nandroidx/compose/ui/platform/AbstractComposeView\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,768:1\n50#2:769\n47#2:776\n47#2:777\n1#3:770\n27#4,5:771\n*S KotlinDebug\n*F\n+ 1 ComposeView.android.kt\nandroidx/compose/ui/platform/AbstractComposeView\n*L\n139#1:769\n351#1:776\n458#1:777\n339#1:771,5\n*E\n"
    }
.end annotation


# static fields
.field public static final j:I = 0x8


# instance fields
.field private a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/compose/runtime/m0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Landroid/os/IBinder;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/runtime/l0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Landroidx/compose/runtime/m0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Landroidx/compose/ui/platform/l1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Lkotlin/jvm/functions/Function0;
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

.field private g:Z

.field private h:Z

.field private i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/platform/AbstractComposeView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 2
    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/platform/AbstractComposeView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 5
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    const/4 p1, 0x1

    .line 6
    invoke-virtual {p0, p1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 7
    sget-object p1, Landroidx/compose/ui/platform/h5;->a:Landroidx/compose/ui/platform/h5$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    sget-object p1, Landroidx/compose/ui/platform/h5$c;->b:Landroidx/compose/ui/platform/h5$c;

    .line 9
    invoke-virtual {p1, p0}, Landroidx/compose/ui/platform/h5$c;->a(Landroidx/compose/ui/platform/AbstractComposeView;)Lkotlin/jvm/functions/Function0;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/ui/platform/AbstractComposeView;->f:Lkotlin/jvm/functions/Function0;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 10
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/platform/AbstractComposeView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method private final A()Landroidx/compose/runtime/m0;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->d:Landroidx/compose/runtime/m0;

    .line 3
    if-nez v0, :cond_3

    .line 5
    invoke-static {p0}, Landroidx/compose/ui/platform/x5;->e(Landroid/view/View;)Landroidx/compose/runtime/m0;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/AbstractComposeView;->h(Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/m0;

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v0, v1

    .line 17
    :goto_0
    if-nez v0, :cond_3

    .line 19
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->a:Ljava/lang/ref/WeakReference;

    .line 21
    if-eqz v0, :cond_1

    .line 23
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroidx/compose/runtime/m0;

    .line 29
    if-eqz v0, :cond_1

    .line 31
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/AbstractComposeView;->x(Landroidx/compose/runtime/m0;)Z

    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 37
    move-object v1, v0

    .line 38
    :cond_1
    if-nez v1, :cond_2

    .line 40
    invoke-static {p0}, Landroidx/compose/ui/platform/x5;->i(Landroid/view/View;)Landroidx/compose/runtime/w6;

    .line 43
    move-result-object v0

    .line 44
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/AbstractComposeView;->h(Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/m0;

    .line 47
    return-object v0

    .line 48
    :cond_2
    return-object v1

    .line 49
    :cond_3
    return-object v0
.end method

.method private final E(Landroidx/compose/runtime/m0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->d:Landroidx/compose/runtime/m0;

    .line 3
    if-eq v0, p1, :cond_1

    .line 5
    iput-object p1, p0, Landroidx/compose/ui/platform/AbstractComposeView;->d:Landroidx/compose/runtime/m0;

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->a:Ljava/lang/ref/WeakReference;

    .line 12
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/platform/AbstractComposeView;->c:Landroidx/compose/runtime/l0;

    .line 14
    if-eqz p1, :cond_1

    .line 16
    invoke-interface {p1}, Landroidx/compose/runtime/l0;->dispose()V

    .line 19
    iput-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->c:Landroidx/compose/runtime/l0;

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 27
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->m()V

    .line 30
    :cond_1
    return-void
.end method

.method private final F(Landroid/os/IBinder;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->b:Landroid/os/IBinder;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Landroidx/compose/ui/platform/AbstractComposeView;->b:Landroid/os/IBinder;

    .line 7
    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Landroidx/compose/ui/platform/AbstractComposeView;->a:Ljava/lang/ref/WeakReference;

    .line 10
    :cond_0
    return-void
.end method

.method private final I(Landroid/view/View;Landroidx/compose/ui/platform/l1;)Landroidx/compose/ui/platform/l1;
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->A()Landroidx/compose/runtime/m0;

    .line 4
    move-result-object v2

    .line 5
    invoke-static {p1}, Landroidx/lifecycle/q2;->a(Landroid/view/View;)Landroidx/lifecycle/o0;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1}, Landroidx/lifecycle/s2;->a(Landroid/view/View;)Landroidx/lifecycle/o2;

    .line 12
    move-result-object v5

    .line 13
    invoke-static {p1}, Landroidx/savedstate/r;->a(Landroid/view/View;)Landroidx/savedstate/m;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p2}, Landroidx/compose/ui/platform/l1;->i()Landroidx/compose/runtime/m0;

    .line 20
    move-result-object v3

    .line 21
    if-ne v2, v3, :cond_0

    .line 23
    invoke-virtual {p2}, Landroidx/compose/ui/platform/l1;->p()Landroidx/lifecycle/o0;

    .line 26
    move-result-object v3

    .line 27
    if-ne v0, v3, :cond_0

    .line 29
    invoke-virtual {p2}, Landroidx/compose/ui/platform/l1;->y()Landroidx/lifecycle/o2;

    .line 32
    move-result-object v3

    .line 33
    if-ne v5, v3, :cond_0

    .line 35
    invoke-virtual {p2}, Landroidx/compose/ui/platform/l1;->r()Landroidx/savedstate/m;

    .line 38
    move-result-object v3

    .line 39
    if-ne v1, v3, :cond_0

    .line 41
    return-object p2

    .line 42
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/runtime/m0;->k()Lkotlin/coroutines/CoroutineContext;

    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {p2}, Landroidx/compose/ui/platform/l1;->i()Landroidx/compose/runtime/m0;

    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {v4}, Landroidx/compose/runtime/m0;->k()Lkotlin/coroutines/CoroutineContext;

    .line 53
    move-result-object v4

    .line 54
    if-eq v3, v4, :cond_1

    .line 56
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->l()V

    .line 59
    :cond_1
    if-nez v0, :cond_2

    .line 61
    invoke-virtual {p2}, Landroidx/compose/ui/platform/l1;->p()Landroidx/lifecycle/o0;

    .line 64
    move-result-object v0

    .line 65
    :cond_2
    move-object v3, v0

    .line 66
    if-nez v1, :cond_3

    .line 68
    invoke-virtual {p2}, Landroidx/compose/ui/platform/l1;->r()Landroidx/savedstate/m;

    .line 71
    move-result-object v1

    .line 72
    :cond_3
    move-object v0, p2

    .line 73
    move-object v4, v1

    .line 74
    move-object v1, p1

    .line 75
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/platform/l1;->b(Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;)Landroidx/compose/ui/platform/l1;

    .line 78
    move-result-object p1

    .line 79
    invoke-static {v1, p1}, Landroidx/compose/ui/platform/n1;->j(Landroid/view/View;Landroidx/compose/ui/platform/l1;)V

    .line 82
    return-object p1
.end method

.method public static e(Landroidx/compose/ui/platform/AbstractComposeView;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->g()V

    .line 4
    return-void
.end method

.method private final g()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 11
    move-result-object v0

    .line 12
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/AbstractComposeView;->F(Landroid/os/IBinder;)V

    .line 15
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->e:Landroidx/compose/ui/platform/l1;

    .line 17
    if-nez v0, :cond_3

    .line 19
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x0

    .line 24
    if-nez v0, :cond_1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 31
    move-result-object v0

    .line 32
    instance-of v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 34
    if-eqz v2, :cond_2

    .line 36
    move-object v1, v0

    .line 37
    check-cast v1, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 39
    :cond_2
    :goto_0
    if-eqz v1, :cond_3

    .line 41
    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->M1()Landroidx/compose/ui/platform/l1;

    .line 44
    move-result-object v0

    .line 45
    invoke-static {p0}, Landroidx/compose/ui/platform/n1;->a(Landroid/view/View;)Landroid/view/View;

    .line 48
    move-result-object v2

    .line 49
    invoke-direct {p0, v2, v0}, Landroidx/compose/ui/platform/AbstractComposeView;->I(Landroid/view/View;Landroidx/compose/ui/platform/l1;)Landroidx/compose/ui/platform/l1;

    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v1, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->V2(Landroidx/compose/ui/platform/l1;)V

    .line 56
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->s()Z

    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_4

    .line 62
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->m()V

    .line 65
    :cond_4
    :goto_1
    return-void
.end method

.method private final h(Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/m0;
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/AbstractComposeView;->x(Landroidx/compose/runtime/m0;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    move-object v0, p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_1

    .line 12
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 14
    invoke-direct {v1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 17
    iput-object v1, p0, Landroidx/compose/ui/platform/AbstractComposeView;->a:Ljava/lang/ref/WeakReference;

    .line 19
    :cond_1
    return-object p1
.end method

.method private final i()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    const-string v2, "Cannot add views to "

    .line 12
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    const-string v2, "; only Compose content is supported"

    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    move-result-object v1

    .line 35
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 38
    throw v0
.end method

.method private final m()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->c:Landroidx/compose/runtime/l0;

    .line 3
    if-nez v0, :cond_1

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    :try_start_0
    iput-boolean v1, p0, Landroidx/compose/ui/platform/AbstractComposeView;->h:Z

    .line 9
    const-string v2, "Compose:initializeView"

    .line 11
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    :try_start_1
    iget-object v2, p0, Landroidx/compose/ui/platform/AbstractComposeView;->e:Landroidx/compose/ui/platform/l1;

    .line 16
    if-nez v2, :cond_0

    .line 18
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->z()Landroidx/compose/ui/platform/l1;

    .line 21
    move-result-object v2

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    new-instance v3, Landroidx/compose/ui/platform/AbstractComposeView$a;

    .line 27
    invoke-direct {v3, p0}, Landroidx/compose/ui/platform/AbstractComposeView$a;-><init>(Landroidx/compose/ui/platform/AbstractComposeView;)V

    .line 30
    new-instance v4, Landroidx/compose/runtime/internal/z;

    .line 32
    const v5, 0x3bca7461

    .line 35
    invoke-direct {v4, v5, v1, v3}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 38
    invoke-static {p0, v2, v4}, Landroidx/compose/ui/platform/b6;->b(Landroidx/compose/ui/platform/AbstractComposeView;Landroidx/compose/ui/platform/l1;Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/l0;

    .line 41
    move-result-object v1

    .line 42
    iput-object v1, p0, Landroidx/compose/ui/platform/AbstractComposeView;->c:Landroidx/compose/runtime/l0;

    .line 44
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 49
    iput-boolean v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->h:Z

    .line 51
    return-void

    .line 52
    :catchall_1
    move-exception v1

    .line 53
    goto :goto_2

    .line 54
    :goto_1
    :try_start_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 57
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 58
    :goto_2
    iput-boolean v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->h:Z

    .line 60
    throw v1

    .line 61
    :cond_1
    return-void
.end method

.method public static synthetic p()V
    .locals 0
    .annotation build Landroidx/compose/ui/platform/a2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static synthetic q()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic u()V
    .locals 0
    .annotation build Landroidx/compose/ui/x;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final x(Landroidx/compose/runtime/m0;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/runtime/w6;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    check-cast p1, Landroidx/compose/runtime/w6;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/runtime/w6;->H0()Lkotlinx/coroutines/flow/x0;

    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1}, Lkotlinx/coroutines/flow/x0;->getValue()Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/compose/runtime/w6$e;

    .line 17
    sget-object v0, Landroidx/compose/runtime/w6$e;->ShuttingDown:Landroidx/compose/runtime/w6$e;

    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 22
    move-result p1

    .line 23
    if-lez p1, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return p1

    .line 28
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 29
    return p1
.end method

.method private static final y(Landroidx/compose/ui/platform/AbstractComposeView;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->g()V

    .line 4
    return-void
.end method

.method private final z()Landroidx/compose/ui/platform/l1;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 8
    :cond_0
    move-object v0, v1

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    move-result-object v0

    .line 15
    instance-of v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 17
    if-eqz v2, :cond_2

    .line 19
    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 21
    goto :goto_0

    .line 22
    :cond_2
    move-object v0, v1

    .line 23
    :goto_0
    if-eqz v0, :cond_0

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->M1()Landroidx/compose/ui/platform/l1;

    .line 28
    move-result-object v0

    .line 29
    :goto_1
    invoke-static {p0}, Landroidx/compose/ui/platform/n1;->a(Landroid/view/View;)Landroid/view/View;

    .line 32
    move-result-object v3

    .line 33
    invoke-static {v3}, Landroidx/compose/ui/platform/n1;->g(Landroid/view/View;)Landroidx/compose/ui/platform/l1;

    .line 36
    move-result-object v2

    .line 37
    if-nez v2, :cond_b

    .line 39
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->A()Landroidx/compose/runtime/m0;

    .line 42
    move-result-object v4

    .line 43
    invoke-static {v3}, Landroidx/lifecycle/q2;->a(Landroid/view/View;)Landroidx/lifecycle/o0;

    .line 46
    move-result-object v2

    .line 47
    if-nez v2, :cond_4

    .line 49
    if-eqz v0, :cond_3

    .line 51
    invoke-virtual {v0}, Landroidx/compose/ui/platform/l1;->p()Landroidx/lifecycle/o0;

    .line 54
    move-result-object v2

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    move-object v2, v1

    .line 57
    :goto_2
    if-eqz v2, :cond_5

    .line 59
    :cond_4
    move-object v5, v2

    .line 60
    goto :goto_3

    .line 61
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 63
    const-string v1, "Composed into the View which doesn\'t propagate ViewTreeLifecycleOwner!"

    .line 65
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    throw v0

    .line 69
    :goto_3
    invoke-static {v3}, Landroidx/savedstate/r;->a(Landroid/view/View;)Landroidx/savedstate/m;

    .line 72
    move-result-object v2

    .line 73
    if-nez v2, :cond_7

    .line 75
    if-eqz v0, :cond_6

    .line 77
    invoke-virtual {v0}, Landroidx/compose/ui/platform/l1;->r()Landroidx/savedstate/m;

    .line 80
    move-result-object v2

    .line 81
    goto :goto_4

    .line 82
    :cond_6
    move-object v2, v1

    .line 83
    :goto_4
    if-eqz v2, :cond_8

    .line 85
    :cond_7
    move-object v6, v2

    .line 86
    goto :goto_5

    .line 87
    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 89
    const-string v1, "Composed into the View which doesn\'t propagate ViewTreeSavedStateRegistryOwner!"

    .line 91
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 94
    throw v0

    .line 95
    :goto_5
    invoke-static {v3}, Landroidx/lifecycle/s2;->a(Landroid/view/View;)Landroidx/lifecycle/o2;

    .line 98
    move-result-object v2

    .line 99
    if-nez v2, :cond_a

    .line 101
    if-eqz v0, :cond_9

    .line 103
    invoke-virtual {v0}, Landroidx/compose/ui/platform/l1;->y()Landroidx/lifecycle/o2;

    .line 106
    move-result-object v1

    .line 107
    :cond_9
    move-object v7, v1

    .line 108
    goto :goto_6

    .line 109
    :cond_a
    move-object v7, v2

    .line 110
    :goto_6
    new-instance v2, Landroidx/compose/ui/platform/l1;

    .line 112
    invoke-direct/range {v2 .. v7}, Landroidx/compose/ui/platform/l1;-><init>(Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;)V

    .line 115
    invoke-static {v3, v2}, Landroidx/compose/ui/platform/n1;->j(Landroid/view/View;Landroidx/compose/ui/platform/l1;)V

    .line 118
    return-object v2

    .line 119
    :cond_b
    invoke-direct {p0, v3, v2}, Landroidx/compose/ui/platform/AbstractComposeView;->I(Landroid/view/View;Landroidx/compose/ui/platform/l1;)Landroidx/compose/ui/platform/l1;

    .line 122
    move-result-object v0

    .line 123
    return-object v0
.end method


# virtual methods
.method public final B(I)V
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/i0$b;->I:I

    .line 3
    invoke-static {p1}, Landroidx/compose/ui/platform/y0;->c(I)Landroidx/compose/ui/platform/y0;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final C(Landroidx/compose/ui/platform/l1;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/platform/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->e:Landroidx/compose/ui/platform/l1;

    .line 3
    if-eq v0, p1, :cond_4

    .line 5
    if-nez p1, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->l()V

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_3

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 21
    move-result-object v0

    .line 22
    instance-of v1, v0, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 24
    if-eqz v1, :cond_1

    .line 26
    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_0
    if-eqz v0, :cond_3

    .line 32
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/platform/l1;->i()Landroidx/compose/runtime/m0;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Landroidx/compose/runtime/m0;->k()Lkotlin/coroutines/CoroutineContext;

    .line 43
    move-result-object v2

    .line 44
    if-eq v1, v2, :cond_2

    .line 46
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->l()V

    .line 49
    :cond_2
    invoke-virtual {v0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->V2(Landroidx/compose/ui/platform/l1;)V

    .line 52
    :cond_3
    :goto_1
    iput-object p1, p0, Landroidx/compose/ui/platform/AbstractComposeView;->e:Landroidx/compose/ui/platform/l1;

    .line 54
    :cond_4
    return-void
.end method

.method public final D(Landroidx/compose/runtime/m0;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/AbstractComposeView;->E(Landroidx/compose/runtime/m0;)V

    .line 4
    return-void
.end method

.method public final G(Z)V
    .locals 1

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/platform/AbstractComposeView;->g:Z

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    check-cast v0, Landroidx/compose/ui/node/z1;

    .line 12
    invoke-interface {v0, p1}, Landroidx/compose/ui/node/z1;->i0(Z)V

    .line 15
    :cond_0
    return-void
.end method

.method public final H(Landroidx/compose/ui/platform/h5;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/platform/h5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->f:Lkotlin/jvm/functions/Function0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    :cond_0
    invoke-interface {p1, p0}, Landroidx/compose/ui/platform/h5;->a(Landroidx/compose/ui/platform/AbstractComposeView;)Lkotlin/jvm/functions/Function0;

    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Landroidx/compose/ui/platform/AbstractComposeView;->f:Lkotlin/jvm/functions/Function0;

    .line 14
    return-void
.end method

.method public addView(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->i()V

    .line 2
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void
.end method

.method public addView(Landroid/view/View;I)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->i()V

    .line 4
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    return-void
.end method

.method public addView(Landroid/view/View;II)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 5
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->i()V

    .line 6
    invoke-super {p0, p1, p2, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    return-void
.end method

.method public addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 9
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->i()V

    .line 10
    invoke-super {p0, p1, p2, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 7
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->i()V

    .line 8
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method protected addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)Z
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->i()V

    .line 2
    invoke-super {p0, p1, p2, p3}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)Z

    move-result p1

    return p1
.end method

.method protected addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->i()V

    .line 4
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    move-result p1

    return p1
.end method

.method public abstract f(Landroidx/compose/runtime/h0;I)V
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2555
        key = -0x18141d64
        startOffset = 0x2548
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/ui/n0;
    .end annotation
.end method

.method public isTransitionGroup()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->i:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-super {p0}, Landroid/view/ViewGroup;->isTransitionGroup()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method public final j()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->d:Landroidx/compose/runtime/m0;

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 11
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->e:Landroidx/compose/ui/platform/l1;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {v0}, Landroidx/compose/ui/platform/l1;->v()Landroid/view/View;

    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x1

    .line 28
    if-ne v0, v1, :cond_0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 33
    const-string v1, "createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference."

    .line 35
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    throw v0

    .line 39
    :cond_1
    :goto_0
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->m()V

    .line 42
    return-void
.end method

.method public final k(Landroidx/compose/ui/platform/l1;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/platform/l1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/ui/platform/a2;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/platform/l1;->v()Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AbstractComposeView;->C(Landroidx/compose/ui/platform/l1;)V

    .line 14
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->m()V

    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    const-string v0, "createComposition requires the ComposeViewContext\'s view to be attached to a window."

    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    throw p1
.end method

.method public final l()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 5
    move-result-object v0

    .line 6
    instance-of v1, v0, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 11
    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v0, v2

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->J2()V

    .line 20
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->c:Landroidx/compose/runtime/l0;

    .line 22
    if-eqz v0, :cond_2

    .line 24
    invoke-interface {v0}, Landroidx/compose/runtime/l0;->dispose()V

    .line 27
    :cond_2
    iput-object v2, p0, Landroidx/compose/ui/platform/AbstractComposeView;->c:Landroidx/compose/runtime/l0;

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 32
    return-void
.end method

.method public final n()I
    .locals 2

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/i0$b;->I:I

    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Landroidx/compose/ui/platform/y0;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    check-cast v0, Landroidx/compose/ui/platform/y0;

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    invoke-virtual {v0}, Landroidx/compose/ui/platform/y0;->i()I

    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_1
    sget-object v0, Landroidx/compose/ui/platform/y0;->b:Landroidx/compose/ui/platform/y0$a;

    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Landroidx/compose/ui/platform/y0;->a()I

    .line 30
    move-result v0

    .line 31
    return v0
.end method

.method public final o()Landroidx/compose/ui/platform/l1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->e:Landroidx/compose/ui/platform/l1;

    .line 3
    return-object v0
.end method

.method protected onAttachedToWindow()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 4
    invoke-static {p0}, Landroidx/compose/ui/platform/x5;->h(Landroid/view/View;)Landroid/view/View;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Landroidx/compose/ui/platform/a;

    .line 20
    invoke-direct {v1, p0}, Landroidx/compose/ui/platform/a;-><init>(Landroidx/compose/ui/platform/AbstractComposeView;)V

    .line 23
    invoke-virtual {v0, v1}, Landroid/os/Handler;->postAtFrontOfQueue(Ljava/lang/Runnable;)Z

    .line 26
    return-void

    .line 27
    :cond_0
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->g()V

    .line 30
    return-void
.end method

.method protected final onLayout(ZIIII)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p5}, Landroidx/compose/ui/platform/AbstractComposeView;->v(ZIIII)V

    .line 4
    return-void
.end method

.method protected final onMeasure(II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->m()V

    .line 4
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/platform/AbstractComposeView;->w(II)V

    .line 7
    return-void
.end method

.method public onRtlPropertiesChanged(I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 5
    move-result-object v0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutDirection(I)V

    .line 11
    :cond_0
    return-void
.end method

.method public final r()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->c:Landroidx/compose/runtime/l0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method protected s()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public setTransitionGroup(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setTransitionGroup(Z)V

    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Landroidx/compose/ui/platform/AbstractComposeView;->i:Z

    .line 7
    return-void
.end method

.method public shouldDelayChildPressedState()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final t()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/AbstractComposeView;->g:Z

    .line 3
    return v0
.end method

.method public v(ZIIII)V
    .locals 2

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 5
    move-result-object p1

    .line 6
    if-eqz p1, :cond_0

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 15
    move-result v1

    .line 16
    sub-int/2addr p4, p2

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 20
    move-result p2

    .line 21
    sub-int/2addr p4, p2

    .line 22
    sub-int/2addr p5, p3

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 26
    move-result p2

    .line 27
    sub-int/2addr p5, p2

    .line 28
    invoke-virtual {p1, v0, v1, p4, p5}, Landroid/view/View;->layout(IIII)V

    .line 31
    :cond_0
    return-void
.end method

.method public w(II)V
    .locals 5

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
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 15
    move-result v2

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 19
    move-result v3

    .line 20
    sub-int/2addr v2, v3

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 24
    move-result v3

    .line 25
    sub-int/2addr v2, v3

    .line 26
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 29
    move-result v2

    .line 30
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 33
    move-result v3

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 37
    move-result v4

    .line 38
    sub-int/2addr v3, v4

    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 42
    move-result v4

    .line 43
    sub-int/2addr v3, v4

    .line 44
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 47
    move-result v0

    .line 48
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 51
    move-result p1

    .line 52
    invoke-static {v2, p1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 55
    move-result p1

    .line 56
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 59
    move-result p2

    .line 60
    invoke-static {v0, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 63
    move-result p2

    .line 64
    invoke-virtual {v1, p1, p2}, Landroid/view/View;->measure(II)V

    .line 67
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 70
    move-result p1

    .line 71
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 74
    move-result p2

    .line 75
    add-int/2addr p2, p1

    .line 76
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 79
    move-result p1

    .line 80
    add-int/2addr p1, p2

    .line 81
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 84
    move-result p2

    .line 85
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 88
    move-result v0

    .line 89
    add-int/2addr v0, p2

    .line 90
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 93
    move-result p2

    .line 94
    add-int/2addr p2, v0

    .line 95
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 98
    return-void
.end method

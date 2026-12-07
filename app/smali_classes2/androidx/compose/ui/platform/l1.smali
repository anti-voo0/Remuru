.class public final Landroidx/compose/ui/platform/l1;
.super Ljava/lang/Object;
.source "ComposeViewContext.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation build Landroidx/compose/ui/platform/a2;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nComposeViewContext.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeViewContext.android.kt\nandroidx/compose/ui/platform/ComposeViewContext\n+ 2 AndroidWindowInfo.android.kt\nandroidx/compose/ui/platform/LazyWindowInfo\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,483:1\n56#2:484\n57#2:486\n56#2:487\n57#2:489\n1#3:485\n1#3:488\n1047#4,6:490\n1047#4,6:496\n1047#4,6:503\n75#5:502\n*S KotlinDebug\n*F\n+ 1 ComposeViewContext.android.kt\nandroidx/compose/ui/platform/ComposeViewContext\n*L\n336#1:484\n336#1:486\n362#1:487\n362#1:489\n336#1:485\n362#1:488\n414#1:490,6\n417#1:496,6\n421#1:503,6\n420#1:502\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00e0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0008\u0004*\u0002\u008b\u0001\u0008\u0007\u0018\u00002\u00020\u0001BG\u0008\u0002\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010B;\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0012H\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJA\u0010\u001c\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ*\u0010#\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0011\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u00120 \u00a2\u0006\u0002\u0008!H\u0001\u00a2\u0006\u0004\u0008#\u0010$R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008#\u0010%\u001a\u0004\u0008&\u0010\'R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010(\u001a\u0004\u0008)\u0010*R\u001a\u0010\u0008\u001a\u00020\u00078\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010/\u001a\u0004\u00080\u00101R\u001c\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00082\u00103\u001a\u0004\u00084\u00105R\u001a\u0010;\u001a\u0002068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00087\u00108\u001a\u0004\u00089\u0010:R\u001a\u0010A\u001a\u00020<8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008=\u0010>\u001a\u0004\u0008?\u0010@R\u0014\u0010D\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR \u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00180E8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008)\u0010F\u001a\u0004\u0008G\u0010HR\u001a\u0010L\u001a\u00020I8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008G\u0010J\u001a\u0004\u00082\u0010KR\u001a\u0010R\u001a\u00020M8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008N\u0010O\u001a\u0004\u0008P\u0010QR\u001a\u0010W\u001a\u00020S8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008T\u0010U\u001a\u0004\u0008B\u0010VR\u001a\u0010\\\u001a\u00020X8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008Y\u0010Z\u001a\u0004\u0008=\u0010[R \u0010a\u001a\u00020]8\u0000X\u0080\u0004\u00a2\u0006\u0012\n\u0004\u0008^\u0010_\u0012\u0004\u0008Y\u0010\u0014\u001a\u0004\u0008T\u0010`R \u0010c\u001a\u0008\u0012\u0004\u0012\u00020b0E8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00089\u0010F\u001a\u0004\u0008N\u0010HR\u001a\u0010g\u001a\u00020d8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008-\u0010e\u001a\u0004\u0008^\u0010fR\u001a\u0010l\u001a\u00020h8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008?\u0010i\u001a\u0004\u0008j\u0010kR\u001a\u0010q\u001a\u00020m8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00080\u0010n\u001a\u0004\u0008o\u0010pR\u001a\u0010v\u001a\u00020r8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008o\u0010s\u001a\u0004\u0008t\u0010uR\u001a\u0010{\u001a\u00020w8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008x\u0010y\u001a\u0004\u00087\u0010zR&\u0010\u0081\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00020|8\u0001@BX\u0080\u000e\u00a2\u0006\r\n\u0004\u0008P\u0010~\u001a\u0005\u0008\u007f\u0010\u0080\u0001R(\u0010\u0087\u0001\u001a\u00030\u0082\u00018\u0001@\u0000X\u0080\u000e\u00a2\u0006\u0016\n\u0005\u0008&\u0010\u0083\u0001\u001a\u0005\u0008x\u0010\u0084\u0001\"\u0006\u0008\u0085\u0001\u0010\u0086\u0001R\u001d\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010 8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008j\u0010\u0089\u0001R\u0017\u0010\u008d\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u007f\u0010\u008c\u0001\u00a8\u0006\u008e\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/platform/l1;",
        "",
        "composeViewContext",
        "Landroid/view/View;",
        "view",
        "Landroidx/compose/runtime/m0;",
        "compositionContext",
        "Landroidx/lifecycle/o0;",
        "lifecycleOwner",
        "Landroidx/savedstate/m;",
        "savedStateRegistryOwner",
        "Landroidx/lifecycle/o2;",
        "viewModelStoreOwner",
        "",
        "matchesContext",
        "<init>",
        "(Landroidx/compose/ui/platform/l1;Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;Z)V",
        "(Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;)V",
        "",
        "D",
        "()V",
        "E",
        "A",
        "d",
        "Landroid/content/res/Configuration;",
        "configuration",
        "B",
        "(Landroid/content/res/Configuration;)V",
        "b",
        "(Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;)Landroidx/compose/ui/platform/l1;",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "owner",
        "Lkotlin/Function0;",
        "Landroidx/compose/runtime/q;",
        "content",
        "a",
        "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "Landroid/view/View;",
        "v",
        "()Landroid/view/View;",
        "Landroidx/compose/runtime/m0;",
        "i",
        "()Landroidx/compose/runtime/m0;",
        "c",
        "Landroidx/lifecycle/o0;",
        "p",
        "()Landroidx/lifecycle/o0;",
        "Landroidx/savedstate/m;",
        "r",
        "()Landroidx/savedstate/m;",
        "e",
        "Landroidx/lifecycle/o2;",
        "y",
        "()Landroidx/lifecycle/o2;",
        "Lw0/d;",
        "f",
        "Lw0/d;",
        "o",
        "()Lw0/d;",
        "imageVectorCache",
        "Lw0/g;",
        "g",
        "Lw0/g;",
        "q",
        "()Lw0/g;",
        "resourceIdCache",
        "h",
        "Landroid/content/res/Configuration;",
        "currentConfiguration",
        "Landroidx/compose/runtime/e5;",
        "Landroidx/compose/runtime/e5;",
        "j",
        "()Landroidx/compose/runtime/e5;",
        "Landroidx/compose/ui/platform/d;",
        "Landroidx/compose/ui/platform/d;",
        "()Landroidx/compose/ui/platform/d;",
        "accessibilityManager",
        "Landroidx/compose/ui/platform/n0;",
        "k",
        "Landroidx/compose/ui/platform/n0;",
        "u",
        "()Landroidx/compose/ui/platform/n0;",
        "uriHandler",
        "Landroidx/compose/ui/platform/f;",
        "l",
        "Landroidx/compose/ui/platform/f;",
        "()Landroidx/compose/ui/platform/f;",
        "clipboardManager",
        "Landroidx/compose/ui/platform/e;",
        "m",
        "Landroidx/compose/ui/platform/e;",
        "()Landroidx/compose/ui/platform/e;",
        "clipboard",
        "Landroidx/compose/ui/text/font/x$b;",
        "n",
        "Landroidx/compose/ui/text/font/x$b;",
        "()Landroidx/compose/ui/text/font/x$b;",
        "fontLoader",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "Lq0/a;",
        "Lq0/a;",
        "()Lq0/a;",
        "hapticFeedback",
        "Landroidx/compose/ui/platform/o0;",
        "Landroidx/compose/ui/platform/o0;",
        "w",
        "()Landroidx/compose/ui/platform/o0;",
        "viewConfiguration",
        "Landroidx/compose/ui/node/n0;",
        "Landroidx/compose/ui/node/n0;",
        "s",
        "()Landroidx/compose/ui/node/n0;",
        "sharedDrawScope",
        "Landroidx/compose/ui/platform/s2;",
        "Landroidx/compose/ui/platform/s2;",
        "z",
        "()Landroidx/compose/ui/platform/s2;",
        "windowInfo",
        "Landroidx/compose/ui/graphics/a2;",
        "t",
        "Landroidx/compose/ui/graphics/a2;",
        "()Landroidx/compose/ui/graphics/a2;",
        "canvasHolder",
        "",
        "value",
        "I",
        "x",
        "()I",
        "viewCount",
        "Landroidx/compose/ui/unit/v;",
        "J",
        "()J",
        "C",
        "(J)V",
        "testWindowSize",
        "Landroidx/compose/ui/platform/t1;",
        "Lkotlin/jvm/functions/Function0;",
        "calculateWindowSizeLambda",
        "androidx/compose/ui/platform/l1$e",
        "Landroidx/compose/ui/platform/l1$e;",
        "callback",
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
        "SMAP\nComposeViewContext.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeViewContext.android.kt\nandroidx/compose/ui/platform/ComposeViewContext\n+ 2 AndroidWindowInfo.android.kt\nandroidx/compose/ui/platform/LazyWindowInfo\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,483:1\n56#2:484\n57#2:486\n56#2:487\n57#2:489\n1#3:485\n1#3:488\n1047#4,6:490\n1047#4,6:496\n1047#4,6:503\n75#5:502\n*S KotlinDebug\n*F\n+ 1 ComposeViewContext.android.kt\nandroidx/compose/ui/platform/ComposeViewContext\n*L\n336#1:484\n336#1:486\n362#1:487\n362#1:489\n336#1:485\n362#1:488\n414#1:490,6\n417#1:496,6\n421#1:503,6\n420#1:502\n*E\n"
    }
.end annotation


# static fields
.field public static final y:I = 0x8


# instance fields
.field private final a:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/m0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/lifecycle/o0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/savedstate/m;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/lifecycle/o2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Lw0/d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Lw0/g;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroid/content/res/Configuration;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroid/content/res/Configuration;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/ui/platform/d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/ui/platform/n0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/ui/platform/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Landroidx/compose/ui/platform/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Landroidx/compose/ui/text/font/x$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/font/y$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p:Lq0/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Landroidx/compose/ui/platform/o0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:Landroidx/compose/ui/node/n0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:Landroidx/compose/ui/platform/s2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/ui/graphics/a2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:I

.field private v:J

.field private final w:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/platform/t1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final x:Landroidx/compose/ui/platform/l1$e;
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

.method public constructor <init>(Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;)V
    .locals 10
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/lifecycle/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/savedstate/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/lifecycle/o2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 63
    invoke-static {p1}, Landroidx/compose/ui/platform/n1;->d(Landroid/view/View;)Landroidx/compose/ui/platform/l1;

    move-result-object v1

    const/16 v8, 0x40

    const/4 v9, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    .line 64
    invoke-direct/range {v0 .. v9}, Landroidx/compose/ui/platform/l1;-><init>(Landroidx/compose/ui/platform/l1;Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    .prologue
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_0

    .line 52
    invoke-static {p1}, Landroidx/compose/ui/platform/x5;->e(Landroid/view/View;)Landroidx/compose/runtime/m0;

    move-result-object p2

    if-nez p2, :cond_0

    invoke-static {p1}, Landroidx/compose/ui/platform/x5;->i(Landroid/view/View;)Landroidx/compose/runtime/w6;

    move-result-object p2

    :cond_0
    move-object v2, p2

    and-int/lit8 p2, p6, 0x4

    if-eqz p2, :cond_1

    .line 53
    invoke-static {p1}, Landroidx/lifecycle/q2;->a(Landroid/view/View;)Landroidx/lifecycle/o0;

    move-result-object p3

    if-eqz p3, :cond_2

    :cond_1
    move-object v3, p3

    goto :goto_0

    .line 54
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 55
    const-string p2, "Composed into a View which doesn\'t propagate ViewTreeLifecycleOwner!"

    .line 56
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_0
    and-int/lit8 p2, p6, 0x8

    if-eqz p2, :cond_3

    .line 57
    invoke-static {p1}, Landroidx/savedstate/r;->a(Landroid/view/View;)Landroidx/savedstate/m;

    move-result-object p4

    if-eqz p4, :cond_4

    :cond_3
    move-object v4, p4

    goto :goto_1

    .line 58
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 59
    const-string p2, "Composed into a View which doesn\'t propagate ViewTreeSavedStateRegistryOwner!"

    .line 60
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_1
    and-int/lit8 p2, p6, 0x10

    if-eqz p2, :cond_5

    .line 61
    invoke-static {p1}, Landroidx/lifecycle/s2;->a(Landroid/view/View;)Landroidx/lifecycle/o2;

    move-result-object p5

    :cond_5
    move-object v0, p0

    move-object v1, p1

    move-object v5, p5

    .line 62
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/platform/l1;-><init>(Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;)V

    return-void
.end method

.method private constructor <init>(Landroidx/compose/ui/platform/l1;Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Landroidx/compose/ui/platform/l1;->a:Landroid/view/View;

    .line 3
    iput-object p3, p0, Landroidx/compose/ui/platform/l1;->b:Landroidx/compose/runtime/m0;

    .line 4
    iput-object p4, p0, Landroidx/compose/ui/platform/l1;->c:Landroidx/lifecycle/o0;

    .line 5
    iput-object p5, p0, Landroidx/compose/ui/platform/l1;->d:Landroidx/savedstate/m;

    .line 6
    iput-object p6, p0, Landroidx/compose/ui/platform/l1;->e:Landroidx/lifecycle/o2;

    if-eqz p7, :cond_0

    .line 7
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    iget-object p3, p1, Landroidx/compose/ui/platform/l1;->f:Lw0/d;

    goto :goto_0

    .line 8
    :cond_0
    new-instance p3, Lw0/d;

    invoke-direct {p3}, Lw0/d;-><init>()V

    .line 9
    :goto_0
    iput-object p3, p0, Landroidx/compose/ui/platform/l1;->f:Lw0/d;

    if-eqz p1, :cond_1

    .line 10
    iget-object p3, p1, Landroidx/compose/ui/platform/l1;->g:Lw0/g;

    if-nez p3, :cond_2

    :cond_1
    new-instance p3, Lw0/g;

    invoke-direct {p3}, Lw0/g;-><init>()V

    :cond_2
    iput-object p3, p0, Landroidx/compose/ui/platform/l1;->g:Lw0/g;

    if-eqz p7, :cond_3

    .line 11
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    iget-object p3, p1, Landroidx/compose/ui/platform/l1;->h:Landroid/content/res/Configuration;

    goto :goto_1

    .line 12
    :cond_3
    new-instance p3, Landroid/content/res/Configuration;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p4

    invoke-virtual {p4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    invoke-virtual {p4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p4

    invoke-direct {p3, p4}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 13
    :goto_1
    iput-object p3, p0, Landroidx/compose/ui/platform/l1;->h:Landroid/content/res/Configuration;

    const/4 p4, 0x0

    if-eqz p7, :cond_4

    .line 14
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    iget-object p3, p1, Landroidx/compose/ui/platform/l1;->i:Landroidx/compose/runtime/e5;

    goto :goto_2

    .line 15
    :cond_4
    new-instance p5, Landroid/content/res/Configuration;

    invoke-direct {p5, p3}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    const/4 p3, 0x2

    invoke-static {p5, p4, p3, p4}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p3

    .line 16
    :goto_2
    iput-object p3, p0, Landroidx/compose/ui/platform/l1;->i:Landroidx/compose/runtime/e5;

    if-eqz p7, :cond_5

    .line 17
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    iget-object p3, p1, Landroidx/compose/ui/platform/l1;->j:Landroidx/compose/ui/platform/d;

    goto :goto_3

    .line 18
    :cond_5
    new-instance p3, Landroidx/compose/ui/platform/d;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p5

    invoke-direct {p3, p5}, Landroidx/compose/ui/platform/d;-><init>(Landroid/content/Context;)V

    .line 19
    :goto_3
    iput-object p3, p0, Landroidx/compose/ui/platform/l1;->j:Landroidx/compose/ui/platform/d;

    if-eqz p7, :cond_6

    .line 20
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    iget-object p3, p1, Landroidx/compose/ui/platform/l1;->k:Landroidx/compose/ui/platform/n0;

    goto :goto_4

    .line 21
    :cond_6
    new-instance p3, Landroidx/compose/ui/platform/n0;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p5

    invoke-direct {p3, p5}, Landroidx/compose/ui/platform/n0;-><init>(Landroid/content/Context;)V

    .line 22
    :goto_4
    iput-object p3, p0, Landroidx/compose/ui/platform/l1;->k:Landroidx/compose/ui/platform/n0;

    if-eqz p7, :cond_7

    .line 23
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    iget-object p3, p1, Landroidx/compose/ui/platform/l1;->l:Landroidx/compose/ui/platform/f;

    goto :goto_5

    .line 24
    :cond_7
    new-instance p3, Landroidx/compose/ui/platform/f;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p5

    invoke-direct {p3, p5}, Landroidx/compose/ui/platform/f;-><init>(Landroid/content/Context;)V

    .line 25
    :goto_5
    iput-object p3, p0, Landroidx/compose/ui/platform/l1;->l:Landroidx/compose/ui/platform/f;

    if-eqz p7, :cond_8

    .line 26
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    iget-object p3, p1, Landroidx/compose/ui/platform/l1;->m:Landroidx/compose/ui/platform/e;

    goto :goto_6

    .line 27
    :cond_8
    new-instance p5, Landroidx/compose/ui/platform/e;

    invoke-direct {p5, p3}, Landroidx/compose/ui/platform/e;-><init>(Landroidx/compose/ui/platform/f;)V

    move-object p3, p5

    .line 28
    :goto_6
    iput-object p3, p0, Landroidx/compose/ui/platform/l1;->m:Landroidx/compose/ui/platform/e;

    if-eqz p7, :cond_9

    .line 29
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    iget-object p3, p1, Landroidx/compose/ui/platform/l1;->n:Landroidx/compose/ui/text/font/x$b;

    goto :goto_7

    .line 30
    :cond_9
    new-instance p3, Landroidx/compose/ui/platform/g0;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p5

    invoke-direct {p3, p5}, Landroidx/compose/ui/platform/g0;-><init>(Landroid/content/Context;)V

    .line 31
    :goto_7
    iput-object p3, p0, Landroidx/compose/ui/platform/l1;->n:Landroidx/compose/ui/text/font/x$b;

    if-eqz p7, :cond_a

    .line 32
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    iget-object p3, p1, Landroidx/compose/ui/platform/l1;->o:Landroidx/compose/runtime/e5;

    goto :goto_8

    .line 33
    :cond_a
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p3

    invoke-static {p3}, Landroidx/compose/ui/text/font/h0;->a(Landroid/content/Context;)Landroidx/compose/ui/text/font/y$b;

    move-result-object p3

    invoke-static {}, Landroidx/compose/runtime/t8;->v()Landroidx/compose/runtime/r8;

    move-result-object p5

    invoke-static {p3, p5}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    move-result-object p3

    .line 34
    :goto_8
    iput-object p3, p0, Landroidx/compose/ui/platform/l1;->o:Landroidx/compose/runtime/e5;

    if-eqz p1, :cond_b

    .line 35
    iget-object p3, p1, Landroidx/compose/ui/platform/l1;->a:Landroid/view/View;

    goto :goto_9

    :cond_b
    move-object p3, p4

    :goto_9
    if-ne p2, p3, :cond_c

    .line 36
    iget-object p3, p1, Landroidx/compose/ui/platform/l1;->p:Lq0/a;

    goto :goto_a

    .line 37
    :cond_c
    new-instance p3, Lq0/c;

    invoke-direct {p3, p2}, Lq0/c;-><init>(Landroid/view/View;)V

    .line 38
    :goto_a
    iput-object p3, p0, Landroidx/compose/ui/platform/l1;->p:Lq0/a;

    if-eqz p7, :cond_d

    .line 39
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    iget-object p2, p1, Landroidx/compose/ui/platform/l1;->q:Landroidx/compose/ui/platform/o0;

    goto :goto_b

    .line 40
    :cond_d
    new-instance p3, Landroidx/compose/ui/platform/o0;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p2

    invoke-direct {p3, p2}, Landroidx/compose/ui/platform/o0;-><init>(Landroid/view/ViewConfiguration;)V

    move-object p2, p3

    .line 41
    :goto_b
    iput-object p2, p0, Landroidx/compose/ui/platform/l1;->q:Landroidx/compose/ui/platform/o0;

    if-eqz p1, :cond_e

    .line 42
    iget-object p2, p1, Landroidx/compose/ui/platform/l1;->r:Landroidx/compose/ui/node/n0;

    if-nez p2, :cond_f

    :cond_e
    new-instance p2, Landroidx/compose/ui/node/n0;

    const/4 p3, 0x1

    invoke-direct {p2, p4, p3, p4}, Landroidx/compose/ui/node/n0;-><init>(Landroidx/compose/ui/graphics/drawscope/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    :cond_f
    iput-object p2, p0, Landroidx/compose/ui/platform/l1;->r:Landroidx/compose/ui/node/n0;

    .line 43
    new-instance p2, Landroidx/compose/ui/platform/s2;

    invoke-direct {p2}, Landroidx/compose/ui/platform/s2;-><init>()V

    iput-object p2, p0, Landroidx/compose/ui/platform/l1;->s:Landroidx/compose/ui/platform/s2;

    if-eqz p1, :cond_10

    .line 44
    iget-object p1, p1, Landroidx/compose/ui/platform/l1;->t:Landroidx/compose/ui/graphics/a2;

    if-nez p1, :cond_11

    :cond_10
    new-instance p1, Landroidx/compose/ui/graphics/a2;

    invoke-direct {p1}, Landroidx/compose/ui/graphics/a2;-><init>()V

    :cond_11
    iput-object p1, p0, Landroidx/compose/ui/platform/l1;->t:Landroidx/compose/ui/graphics/a2;

    .line 45
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    move-result-wide p1

    .line 47
    iput-wide p1, p0, Landroidx/compose/ui/platform/l1;->v:J

    .line 48
    new-instance p1, Landroidx/compose/ui/platform/l1$d;

    invoke-direct {p1, p0}, Landroidx/compose/ui/platform/l1$d;-><init>(Landroidx/compose/ui/platform/l1;)V

    iput-object p1, p0, Landroidx/compose/ui/platform/l1;->w:Lkotlin/jvm/functions/Function0;

    .line 49
    new-instance p1, Landroidx/compose/ui/platform/l1$e;

    invoke-direct {p1, p0}, Landroidx/compose/ui/platform/l1$e;-><init>(Landroidx/compose/ui/platform/l1;)V

    iput-object p1, p0, Landroidx/compose/ui/platform/l1;->x:Landroidx/compose/ui/platform/l1$e;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/compose/ui/platform/l1;Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 8

    .prologue
    and-int/lit8 v0, p8, 0x40

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    .line 50
    iget-object p7, p1, Landroidx/compose/ui/platform/l1;->a:Landroid/view/View;

    if-eqz p7, :cond_0

    invoke-virtual {p7}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p7

    goto :goto_0

    :cond_0
    const/4 p7, 0x0

    :goto_0
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p7

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    move v7, p7

    .line 51
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/platform/l1;-><init>(Landroidx/compose/ui/platform/l1;Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;Z)V

    return-void
.end method

.method private final D()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->a:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/platform/l1;->x:Landroidx/compose/ui/platform/l1$e;

    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 12
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->a:Landroid/view/View;

    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0, v0}, Landroidx/compose/ui/platform/l1;->B(Landroid/content/res/Configuration;)V

    .line 25
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->s:Landroidx/compose/ui/platform/s2;

    .line 27
    iget-object v1, p0, Landroidx/compose/ui/platform/l1;->a:Landroid/view/View;

    .line 29
    invoke-virtual {v1}, Landroid/view/View;->hasWindowFocus()Z

    .line 32
    move-result v1

    .line 33
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/s2;->h(Z)V

    .line 36
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->s:Landroidx/compose/ui/platform/s2;

    .line 38
    iget-object v1, p0, Landroidx/compose/ui/platform/l1;->w:Lkotlin/jvm/functions/Function0;

    .line 40
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/s2;->g(Lkotlin/jvm/functions/Function0;)V

    .line 43
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->s:Landroidx/compose/ui/platform/s2;

    .line 45
    iget-object v1, p0, Landroidx/compose/ui/platform/l1;->w:Lkotlin/jvm/functions/Function0;

    .line 47
    invoke-static {v0}, Landroidx/compose/ui/platform/s2;->e(Landroidx/compose/ui/platform/s2;)Landroidx/compose/runtime/e5;

    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_0

    .line 53
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 56
    move-result-object v1

    .line 57
    invoke-interface {v0, v1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 60
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->a:Landroid/view/View;

    .line 62
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 65
    move-result-object v0

    .line 66
    iget-object v1, p0, Landroidx/compose/ui/platform/l1;->x:Landroidx/compose/ui/platform/l1$e;

    .line 68
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 71
    return-void
.end method

.method private final E()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->a:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/platform/l1;->x:Landroidx/compose/ui/platform/l1$e;

    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 12
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->s:Landroidx/compose/ui/platform/s2;

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/s2;->g(Lkotlin/jvm/functions/Function0;)V

    .line 18
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->a:Landroid/view/View;

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Landroidx/compose/ui/platform/l1;->x:Landroidx/compose/ui/platform/l1$e;

    .line 26
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 29
    return-void
.end method

.method public static synthetic c(Landroidx/compose/ui/platform/l1;Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;ILjava/lang/Object;)Landroidx/compose/ui/platform/l1;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 3
    if-eqz p7, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/ui/platform/l1;->a:Landroid/view/View;

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 9
    if-eqz p7, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/compose/ui/platform/l1;->b:Landroidx/compose/runtime/m0;

    .line 13
    :cond_1
    and-int/lit8 p7, p6, 0x4

    .line 15
    if-eqz p7, :cond_2

    .line 17
    iget-object p3, p0, Landroidx/compose/ui/platform/l1;->c:Landroidx/lifecycle/o0;

    .line 19
    :cond_2
    and-int/lit8 p7, p6, 0x8

    .line 21
    if-eqz p7, :cond_3

    .line 23
    iget-object p4, p0, Landroidx/compose/ui/platform/l1;->d:Landroidx/savedstate/m;

    .line 25
    :cond_3
    and-int/lit8 p6, p6, 0x10

    .line 27
    if-eqz p6, :cond_4

    .line 29
    iget-object p5, p0, Landroidx/compose/ui/platform/l1;->e:Landroidx/lifecycle/o2;

    .line 31
    :cond_4
    move-object p6, p4

    .line 32
    move-object p7, p5

    .line 33
    move-object p4, p2

    .line 34
    move-object p5, p3

    .line 35
    move-object p2, p0

    .line 36
    move-object p3, p1

    .line 37
    invoke-virtual/range {p2 .. p7}, Landroidx/compose/ui/platform/l1;->b(Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;)Landroidx/compose/ui/platform/l1;

    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public static synthetic m()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/l1;->u:I

    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Landroidx/compose/ui/platform/l1;->u:I

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-direct {p0}, Landroidx/compose/ui/platform/l1;->D()V

    .line 12
    :cond_0
    return-void
.end method

.method public final B(Landroid/content/res/Configuration;)V
    .locals 3
    .param p1    # Landroid/content/res/Configuration;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->h:Landroid/content/res/Configuration;

    .line 3
    invoke-virtual {v0, p1}, Landroid/content/res/Configuration;->updateFrom(Landroid/content/res/Configuration;)I

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/platform/l1;->f:Lw0/d;

    .line 11
    invoke-virtual {v1, v0}, Lw0/d;->c(I)V

    .line 14
    iget-object v1, p0, Landroidx/compose/ui/platform/l1;->i:Landroidx/compose/runtime/e5;

    .line 16
    new-instance v2, Landroid/content/res/Configuration;

    .line 18
    invoke-direct {v2, p1}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 21
    invoke-interface {v1, v2}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 24
    iget-object p1, p0, Landroidx/compose/ui/platform/l1;->g:Lw0/g;

    .line 26
    invoke-virtual {p1}, Lw0/g;->a()V

    .line 29
    const/high16 p1, 0x10000000

    .line 31
    and-int/2addr p1, v0

    .line 32
    if-eqz p1, :cond_0

    .line 34
    iget-object p1, p0, Landroidx/compose/ui/platform/l1;->o:Landroidx/compose/runtime/e5;

    .line 36
    iget-object v1, p0, Landroidx/compose/ui/platform/l1;->a:Landroid/view/View;

    .line 38
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Landroidx/compose/ui/text/font/h0;->a(Landroid/content/Context;)Landroidx/compose/ui/text/font/y$b;

    .line 45
    move-result-object v1

    .line 46
    invoke-interface {p1, v1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 49
    :cond_0
    const p1, -0x5000e280

    .line 52
    and-int/2addr p1, v0

    .line 53
    if-eqz p1, :cond_1

    .line 55
    iget-object p1, p0, Landroidx/compose/ui/platform/l1;->s:Landroidx/compose/ui/platform/s2;

    .line 57
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->w:Lkotlin/jvm/functions/Function0;

    .line 59
    invoke-static {p1}, Landroidx/compose/ui/platform/s2;->e(Landroidx/compose/ui/platform/s2;)Landroidx/compose/runtime/e5;

    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_1

    .line 65
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 68
    move-result-object v0

    .line 69
    invoke-interface {p1, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 72
    :cond_1
    return-void
.end method

.method public final C(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/platform/l1;->v:J

    .line 3
    return-void
.end method

.method public final a(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 24
    .param p1    # Landroidx/compose/ui/platform/AndroidComposeView;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4d02
        key = 0x761ec9f
        startOffset = 0x431a
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/platform/AndroidComposeView;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move/from16 v3, p4

    .line 9
    const v4, 0x761ec9f

    .line 12
    move-object/from16 v5, p3

    .line 14
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v5

    .line 18
    and-int/lit8 v6, v3, 0x6

    .line 20
    if-nez v6, :cond_1

    .line 22
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 25
    move-result v6

    .line 26
    if-eqz v6, :cond_0

    .line 28
    const/4 v6, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v6, 0x2

    .line 31
    :goto_0
    or-int/2addr v6, v3

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v6, v3

    .line 34
    :goto_1
    and-int/lit8 v7, v3, 0x30

    .line 36
    if-nez v7, :cond_3

    .line 38
    invoke-interface {v5, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 41
    move-result v7

    .line 42
    if-eqz v7, :cond_2

    .line 44
    const/16 v7, 0x20

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 v7, 0x10

    .line 49
    :goto_2
    or-int/2addr v6, v7

    .line 50
    :cond_3
    and-int/lit16 v7, v3, 0x180

    .line 52
    if-nez v7, :cond_5

    .line 54
    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 57
    move-result v7

    .line 58
    if-eqz v7, :cond_4

    .line 60
    const/16 v7, 0x100

    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/16 v7, 0x80

    .line 65
    :goto_3
    or-int/2addr v6, v7

    .line 66
    :cond_5
    and-int/lit16 v7, v6, 0x93

    .line 68
    const/16 v8, 0x92

    .line 70
    const/4 v9, 0x1

    .line 71
    if-eq v7, v8, :cond_6

    .line 73
    move v7, v9

    .line 74
    goto :goto_4

    .line 75
    :cond_6
    const/4 v7, 0x0

    .line 76
    :goto_4
    and-int/lit8 v8, v6, 0x1

    .line 78
    invoke-interface {v5, v7, v8}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 81
    move-result v7

    .line 82
    if-eqz v7, :cond_13

    .line 84
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 87
    move-result v7

    .line 88
    if-eqz v7, :cond_7

    .line 90
    const/4 v7, -0x1

    .line 91
    const-string v8, "androidx.compose.ui.platform.ComposeViewContext.ProvideCompositionLocals (ComposeViewContext.android.kt:403)"

    .line 93
    invoke-static {v4, v6, v7, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 96
    :cond_7
    sget v4, Landroidx/compose/ui/i0$b;->M:I

    .line 98
    invoke-virtual {v1, v4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 101
    move-result-object v4

    .line 102
    invoke-static {v4}, Lkotlin/jvm/internal/TypeIntrinsics;->J(Ljava/lang/Object;)Z

    .line 105
    move-result v6

    .line 106
    const/4 v7, 0x0

    .line 107
    if-eqz v6, :cond_8

    .line 109
    check-cast v4, Ljava/util/Set;

    .line 111
    goto :goto_5

    .line 112
    :cond_8
    move-object v4, v7

    .line 113
    :goto_5
    if-nez v4, :cond_b

    .line 115
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 118
    move-result-object v4

    .line 119
    instance-of v6, v4, Landroid/view/View;

    .line 121
    if-eqz v6, :cond_9

    .line 123
    check-cast v4, Landroid/view/View;

    .line 125
    goto :goto_6

    .line 126
    :cond_9
    move-object v4, v7

    .line 127
    :goto_6
    if-eqz v4, :cond_a

    .line 129
    sget v6, Landroidx/compose/ui/i0$b;->M:I

    .line 131
    invoke-virtual {v4, v6}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 134
    move-result-object v4

    .line 135
    goto :goto_7

    .line 136
    :cond_a
    move-object v4, v7

    .line 137
    :goto_7
    invoke-static {v4}, Lkotlin/jvm/internal/TypeIntrinsics;->J(Ljava/lang/Object;)Z

    .line 140
    move-result v6

    .line 141
    if-eqz v6, :cond_c

    .line 143
    move-object v7, v4

    .line 144
    check-cast v7, Ljava/util/Set;

    .line 146
    goto :goto_8

    .line 147
    :cond_b
    move-object v7, v4

    .line 148
    :cond_c
    :goto_8
    if-eqz v7, :cond_d

    .line 150
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->s0()Landroidx/compose/runtime/tooling/j;

    .line 153
    move-result-object v4

    .line 154
    invoke-interface {v7, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 157
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->n0()V

    .line 160
    :cond_d
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 163
    move-result-object v4

    .line 164
    sget-object v6, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 166
    invoke-virtual {v6}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 169
    move-result-object v8

    .line 170
    if-ne v4, v8, :cond_e

    .line 172
    iget-object v4, v0, Landroidx/compose/ui/platform/l1;->d:Landroidx/savedstate/m;

    .line 174
    invoke-static {v1, v4}, Landroidx/compose/ui/platform/y1;->b(Landroid/view/View;Landroidx/savedstate/m;)Landroidx/compose/ui/platform/w1;

    .line 177
    move-result-object v4

    .line 178
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 181
    :cond_e
    check-cast v4, Landroidx/compose/ui/platform/w1;

    .line 183
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 185
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 188
    move-result v10

    .line 189
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 192
    move-result-object v11

    .line 193
    if-nez v10, :cond_f

    .line 195
    invoke-virtual {v6}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 198
    move-result-object v10

    .line 199
    if-ne v11, v10, :cond_10

    .line 201
    :cond_f
    new-instance v11, Landroidx/compose/ui/platform/l1$a;

    .line 203
    invoke-direct {v11, v4}, Landroidx/compose/ui/platform/l1$a;-><init>(Landroidx/compose/ui/platform/w1;)V

    .line 206
    invoke-interface {v5, v11}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 209
    :cond_10
    check-cast v11, Lkotlin/jvm/functions/Function1;

    .line 211
    const/4 v10, 0x6

    .line 212
    invoke-static {v8, v11, v5, v10}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 215
    invoke-static {}, Landroidx/compose/ui/platform/o1;->A()Landroidx/compose/runtime/r0;

    .line 218
    move-result-object v8

    .line 219
    invoke-interface {v5, v8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 222
    move-result-object v8

    .line 223
    check-cast v8, Ljava/lang/Boolean;

    .line 225
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 228
    move-result v8

    .line 229
    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->d2()Z

    .line 232
    move-result v10

    .line 233
    or-int/2addr v8, v10

    .line 234
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 237
    move-result v10

    .line 238
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 241
    move-result-object v11

    .line 242
    if-nez v10, :cond_11

    .line 244
    invoke-virtual {v6}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 247
    move-result-object v6

    .line 248
    if-ne v11, v6, :cond_12

    .line 250
    :cond_11
    new-instance v11, Landroidx/compose/ui/platform/q5;

    .line 252
    invoke-direct {v11, v1}, Landroidx/compose/ui/platform/q5;-><init>(Landroid/view/View;)V

    .line 255
    invoke-interface {v5, v11}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 258
    :cond_12
    check-cast v11, Landroidx/compose/ui/platform/q5;

    .line 260
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 263
    move-result-object v6

    .line 264
    iget-object v10, v0, Landroidx/compose/ui/platform/l1;->c:Landroidx/lifecycle/o0;

    .line 266
    invoke-virtual {v6, v10}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 269
    move-result-object v12

    .line 270
    invoke-static {}, Lq3/b;->c()Landroidx/compose/runtime/g6;

    .line 273
    move-result-object v6

    .line 274
    iget-object v10, v0, Landroidx/compose/ui/platform/l1;->d:Landroidx/savedstate/m;

    .line 276
    invoke-virtual {v6, v10}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 279
    move-result-object v13

    .line 280
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->d()Landroidx/compose/runtime/g6;

    .line 283
    move-result-object v6

    .line 284
    iget-object v10, v0, Landroidx/compose/ui/platform/l1;->f:Lw0/d;

    .line 286
    invoke-virtual {v6, v10}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 289
    move-result-object v14

    .line 290
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f()Landroidx/compose/runtime/g6;

    .line 293
    move-result-object v6

    .line 294
    iget-object v10, v0, Landroidx/compose/ui/platform/l1;->g:Lw0/g;

    .line 296
    invoke-virtual {v6, v10}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 299
    move-result-object v15

    .line 300
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c()Landroidx/compose/runtime/g6;

    .line 303
    move-result-object v6

    .line 304
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 307
    move-result-object v10

    .line 308
    invoke-virtual {v6, v10}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 311
    move-result-object v16

    .line 312
    invoke-static {}, Landroidx/compose/runtime/tooling/y;->c()Landroidx/compose/runtime/g6;

    .line 315
    move-result-object v6

    .line 316
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 319
    move-result-object v17

    .line 320
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b()Landroidx/compose/runtime/g6;

    .line 323
    move-result-object v6

    .line 324
    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->O1()Landroid/content/res/Configuration;

    .line 327
    move-result-object v7

    .line 328
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 331
    move-result-object v18

    .line 332
    invoke-static {}, Landroidx/compose/runtime/saveable/z;->g()Landroidx/compose/runtime/g6;

    .line 335
    move-result-object v6

    .line 336
    invoke-virtual {v6, v4}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 339
    move-result-object v19

    .line 340
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->i()Landroidx/compose/runtime/g6;

    .line 343
    move-result-object v4

    .line 344
    invoke-virtual {v4, v1}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 347
    move-result-object v20

    .line 348
    invoke-static {}, Landroidx/compose/ui/platform/o1;->z()Landroidx/compose/runtime/g6;

    .line 351
    move-result-object v4

    .line 352
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 355
    move-result-object v6

    .line 356
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 359
    move-result-object v21

    .line 360
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 363
    move-result-object v4

    .line 364
    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->c()Landroidx/compose/ui/platform/l5;

    .line 367
    move-result-object v6

    .line 368
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 371
    move-result-object v22

    .line 372
    invoke-static {}, Landroidx/compose/runtime/w2;->c()Landroidx/compose/runtime/g6;

    .line 375
    move-result-object v4

    .line 376
    invoke-virtual {v4, v11}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 379
    move-result-object v23

    .line 380
    filled-new-array/range {v12 .. v23}, [Landroidx/compose/runtime/h6;

    .line 383
    move-result-object v4

    .line 384
    new-instance v6, Landroidx/compose/ui/platform/l1$b;

    .line 386
    invoke-direct {v6, v1, v0, v2}, Landroidx/compose/ui/platform/l1$b;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/platform/l1;Lkotlin/jvm/functions/Function2;)V

    .line 389
    const/16 v7, 0x36

    .line 391
    const v8, 0x4e86c15f

    .line 394
    invoke-static {v8, v9, v6, v5, v7}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 397
    move-result-object v6

    .line 398
    sget v7, Landroidx/compose/runtime/h6;->i:I

    .line 400
    or-int/lit8 v7, v7, 0x30

    .line 402
    invoke-static {v4, v6, v5, v7}, Landroidx/compose/runtime/y0;->g([Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 405
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 408
    move-result v4

    .line 409
    if-eqz v4, :cond_14

    .line 411
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 414
    goto :goto_9

    .line 415
    :cond_13
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    .line 418
    :cond_14
    :goto_9
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 421
    move-result-object v4

    .line 422
    if-eqz v4, :cond_15

    .line 424
    new-instance v5, Landroidx/compose/ui/platform/l1$c;

    .line 426
    invoke-direct {v5, v0, v1, v2, v3}, Landroidx/compose/ui/platform/l1$c;-><init>(Landroidx/compose/ui/platform/l1;Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;I)V

    .line 429
    check-cast v4, Landroidx/compose/runtime/m6;

    .line 431
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 434
    :cond_15
    return-void
.end method

.method public final b(Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;)Landroidx/compose/ui/platform/l1;
    .locals 10
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/lifecycle/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/savedstate/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/lifecycle/o2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/platform/l1;

    .line 3
    const/16 v8, 0x40

    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v7, 0x0

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    invoke-direct/range {v0 .. v9}, Landroidx/compose/ui/platform/l1;-><init>(Landroidx/compose/ui/platform/l1;Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    return-object v0
.end method

.method public final d()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/l1;->u:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    iput v0, p0, Landroidx/compose/ui/platform/l1;->u:I

    .line 7
    if-gez v0, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Landroidx/compose/ui/platform/l1;->u:I

    .line 12
    :cond_0
    iget v0, p0, Landroidx/compose/ui/platform/l1;->u:I

    .line 14
    if-nez v0, :cond_1

    .line 16
    invoke-direct {p0}, Landroidx/compose/ui/platform/l1;->E()V

    .line 19
    :cond_1
    return-void
.end method

.method public final e()Landroidx/compose/ui/platform/d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->j:Landroidx/compose/ui/platform/d;

    .line 3
    return-object v0
.end method

.method public final f()Landroidx/compose/ui/graphics/a2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->t:Landroidx/compose/ui/graphics/a2;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/ui/platform/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->m:Landroidx/compose/ui/platform/e;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/compose/ui/platform/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->l:Landroidx/compose/ui/platform/f;

    .line 3
    return-object v0
.end method

.method public final i()Landroidx/compose/runtime/m0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->b:Landroidx/compose/runtime/m0;

    .line 3
    return-object v0
.end method

.method public final j()Landroidx/compose/runtime/e5;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/e5<",
            "Landroid/content/res/Configuration;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->i:Landroidx/compose/runtime/e5;

    .line 3
    return-object v0
.end method

.method public final k()Landroidx/compose/runtime/e5;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/font/y$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->o:Landroidx/compose/runtime/e5;

    .line 3
    return-object v0
.end method

.method public final l()Landroidx/compose/ui/text/font/x$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->n:Landroidx/compose/ui/text/font/x$b;

    .line 3
    return-object v0
.end method

.method public final n()Lq0/a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->p:Lq0/a;

    .line 3
    return-object v0
.end method

.method public final o()Lw0/d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->f:Lw0/d;

    .line 3
    return-object v0
.end method

.method public final p()Landroidx/lifecycle/o0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->c:Landroidx/lifecycle/o0;

    .line 3
    return-object v0
.end method

.method public final q()Lw0/g;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->g:Lw0/g;

    .line 3
    return-object v0
.end method

.method public final r()Landroidx/savedstate/m;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->d:Landroidx/savedstate/m;

    .line 3
    return-object v0
.end method

.method public final s()Landroidx/compose/ui/node/n0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->r:Landroidx/compose/ui/node/n0;

    .line 3
    return-object v0
.end method

.method public final t()J
    .locals 2
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/platform/l1;->v:J

    .line 3
    return-wide v0
.end method

.method public final u()Landroidx/compose/ui/platform/n0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->k:Landroidx/compose/ui/platform/n0;

    .line 3
    return-object v0
.end method

.method public final v()Landroid/view/View;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->a:Landroid/view/View;

    .line 3
    return-object v0
.end method

.method public final w()Landroidx/compose/ui/platform/o0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->q:Landroidx/compose/ui/platform/o0;

    .line 3
    return-object v0
.end method

.method public final x()I
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/l1;->u:I

    .line 3
    return v0
.end method

.method public final y()Landroidx/lifecycle/o2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->e:Landroidx/lifecycle/o2;

    .line 3
    return-object v0
.end method

.method public final z()Landroidx/compose/ui/platform/s2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l1;->s:Landroidx/compose/ui/platform/s2;

    .line 3
    return-object v0
.end method

.class public final Landroidx/compose/foundation/gestures/g5;
.super Ljava/lang/Object;
.source "Scrollable.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/c4;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1170:1\n30#2:1171\n30#2:1175\n53#3,3:1172\n53#3,3:1176\n60#3:1180\n70#3:1183\n70#3:1185\n60#3:1188\n70#3:1190\n60#3:1193\n65#4:1179\n69#4:1182\n69#4:1184\n65#4:1187\n69#4:1189\n65#4:1192\n23#5:1181\n23#5:1186\n23#5:1191\n23#5:1194\n1#6:1195\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic\n*L\n739#1:1171\n740#1:1175\n739#1:1172,3\n740#1:1176,3\n746#1:1180\n746#1:1183\n759#1:1185\n759#1:1188\n761#1:1190\n763#1:1193\n746#1:1179\n746#1:1182\n759#1:1184\n759#1:1187\n761#1:1189\n763#1:1192\n746#1:1181\n759#1:1186\n761#1:1191\n763#1:1194\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008 \n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001a\u0008\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0014*\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ#\u0010\"\u001a\u00020\u001e*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008%\u0010\u0019J\u0011\u0010&\u001a\u00020\u001e*\u00020\u0015\u00a2\u0006\u0004\u0008&\u0010\'J\u0011\u0010(\u001a\u00020\u001e*\u00020\u001e\u00a2\u0006\u0004\u0008(\u0010\u0019J\u0011\u0010)\u001a\u00020\u0015*\u00020\u001e\u00a2\u0006\u0004\u0008)\u0010\u0017J\u0011\u0010*\u001a\u00020\u0015*\u00020\u001e\u00a2\u0006\u0004\u0008*\u0010\u0017J\u0011\u0010+\u001a\u00020\u0014*\u00020\u0015\u00a2\u0006\u0004\u0008+\u0010\'J\u0011\u0010,\u001a\u00020\u0015*\u00020\u0015\u00a2\u0006\u0004\u0008,\u0010-J\u0011\u0010.\u001a\u00020\u001e*\u00020\u001e\u00a2\u0006\u0004\u0008.\u0010\u0019J\u0017\u0010/\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008/\u0010\u0019J \u00103\u001a\u0002022\u0006\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\nH\u0086@\u00a2\u0006\u0004\u00083\u00104J\u0018\u00106\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0004\u00086\u00107J\r\u00108\u001a\u00020\n\u00a2\u0006\u0004\u00088\u00109JC\u0010B\u001a\u0002022\u0008\u0008\u0002\u0010;\u001a\u00020:2\'\u0010A\u001a#\u0008\u0001\u0012\u0004\u0012\u00020=\u0012\n\u0012\u0008\u0012\u0004\u0012\u0002020>\u0012\u0006\u0012\u0004\u0018\u00010?0<\u00a2\u0006\u0002\u0008@H\u0086@\u00a2\u0006\u0004\u0008B\u0010CJ?\u0010D\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008D\u0010EJ\r\u0010F\u001a\u00020\n\u00a2\u0006\u0004\u0008F\u00109R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00086\u0010G\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010KR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u0010NR\u0016\u0010\t\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008O\u0010PR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0016\u0010\r\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR\u001a\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR$\u0010[\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\n8\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008Z\u0010R\u001a\u0004\u0008L\u00109R\u0016\u0010]\u001a\u00020 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\\\u0010)R\u0016\u0010`\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR \u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008f\u0010gR\u0014\u0010j\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008i\u00109\u00a8\u0006k"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/g5;",
        "Landroidx/compose/foundation/gestures/c4;",
        "Landroidx/compose/foundation/gestures/b5;",
        "scrollableState",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "Landroidx/compose/foundation/gestures/y2;",
        "flingBehavior",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "",
        "reverseDirection",
        "Landroidx/compose/ui/input/nestedscroll/b;",
        "nestedScrollDispatcher",
        "Landroidx/compose/foundation/gestures/t3;",
        "onScrollChangedDispatcher",
        "Lkotlin/Function0;",
        "isScrollableNodeAttached",
        "<init>",
        "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/ui/input/nestedscroll/b;Landroidx/compose/foundation/gestures/t3;Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/ui/unit/d0;",
        "",
        "H",
        "(J)F",
        "G",
        "(J)J",
        "newValue",
        "N",
        "(JF)J",
        "Landroidx/compose/foundation/gestures/d4;",
        "Lo0/g;",
        "delta",
        "Landroidx/compose/ui/input/nestedscroll/g;",
        "source",
        "x",
        "(Landroidx/compose/foundation/gestures/d4;JI)J",
        "scroll",
        "s",
        "J",
        "(F)J",
        "F",
        "I",
        "K",
        "L",
        "z",
        "(F)F",
        "A",
        "c",
        "initialVelocity",
        "isMouseWheel",
        "",
        "w",
        "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "available",
        "a",
        "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "E",
        "()Z",
        "Landroidx/compose/foundation/z4;",
        "scrollPriority",
        "Lkotlin/Function2;",
        "Landroidx/compose/foundation/gestures/m3;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "B",
        "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "M",
        "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;)Z",
        "v",
        "Landroidx/compose/foundation/gestures/b5;",
        "t",
        "()Landroidx/compose/foundation/gestures/b5;",
        "D",
        "(Landroidx/compose/foundation/gestures/b5;)V",
        "b",
        "Landroidx/compose/foundation/f5;",
        "Landroidx/compose/foundation/gestures/y2;",
        "d",
        "Landroidx/compose/foundation/gestures/u3;",
        "e",
        "Z",
        "f",
        "Landroidx/compose/ui/input/nestedscroll/b;",
        "g",
        "Landroidx/compose/foundation/gestures/t3;",
        "h",
        "Lkotlin/jvm/functions/Function0;",
        "value",
        "i",
        "isFlinging",
        "j",
        "latestScrollSource",
        "k",
        "Landroidx/compose/foundation/gestures/d4;",
        "outerStateScope",
        "androidx/compose/foundation/gestures/g5$c",
        "l",
        "Landroidx/compose/foundation/gestures/g5$c;",
        "nestedScrollScope",
        "Lkotlin/Function1;",
        "m",
        "Lkotlin/jvm/functions/Function1;",
        "performScrollForOverscroll",
        "u",
        "shouldDispatchOverscroll",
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
        "SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1170:1\n30#2:1171\n30#2:1175\n53#3,3:1172\n53#3,3:1176\n60#3:1180\n70#3:1183\n70#3:1185\n60#3:1188\n70#3:1190\n60#3:1193\n65#4:1179\n69#4:1182\n69#4:1184\n65#4:1187\n69#4:1189\n65#4:1192\n23#5:1181\n23#5:1186\n23#5:1191\n23#5:1194\n1#6:1195\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic\n*L\n739#1:1171\n740#1:1175\n739#1:1172,3\n740#1:1176,3\n746#1:1180\n746#1:1183\n759#1:1185\n759#1:1188\n761#1:1190\n763#1:1193\n746#1:1179\n746#1:1182\n759#1:1184\n759#1:1187\n761#1:1189\n763#1:1192\n746#1:1181\n759#1:1186\n761#1:1191\n763#1:1194\n*E\n"
    }
.end annotation


# static fields
.field public static final n:I = 0x8


# instance fields
.field private a:Landroidx/compose/foundation/gestures/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/foundation/f5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/foundation/gestures/y2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/compose/foundation/gestures/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Z

.field private f:Landroidx/compose/ui/input/nestedscroll/b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Landroidx/compose/foundation/gestures/t3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Z

.field private j:I

.field private k:Landroidx/compose/foundation/gestures/d4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/foundation/gestures/g5$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lo0/g;",
            "Lo0/g;",
            ">;"
        }
    .end annotation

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

.method public constructor <init>(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/ui/input/nestedscroll/b;Landroidx/compose/foundation/gestures/t3;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/b5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/input/nestedscroll/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/gestures/t3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/b5;",
            "Landroidx/compose/foundation/f5;",
            "Landroidx/compose/foundation/gestures/y2;",
            "Landroidx/compose/foundation/gestures/u3;",
            "Z",
            "Landroidx/compose/ui/input/nestedscroll/b;",
            "Landroidx/compose/foundation/gestures/t3;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/g5;->a:Landroidx/compose/foundation/gestures/b5;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/gestures/g5;->b:Landroidx/compose/foundation/f5;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/gestures/g5;->c:Landroidx/compose/foundation/gestures/y2;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/foundation/gestures/g5;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/gestures/g5;->f:Landroidx/compose/ui/input/nestedscroll/b;

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/gestures/g5;->g:Landroidx/compose/foundation/gestures/t3;

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/gestures/g5;->h:Lkotlin/jvm/functions/Function0;

    .line 20
    sget-object p1, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->e()I

    .line 28
    move-result p1

    .line 29
    iput p1, p0, Landroidx/compose/foundation/gestures/g5;->j:I

    .line 31
    invoke-static {}, Landroidx/compose/foundation/gestures/t4;->c()Landroidx/compose/foundation/gestures/d4;

    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Landroidx/compose/foundation/gestures/g5;->k:Landroidx/compose/foundation/gestures/d4;

    .line 37
    new-instance p1, Landroidx/compose/foundation/gestures/g5$c;

    .line 39
    invoke-direct {p1, p0}, Landroidx/compose/foundation/gestures/g5$c;-><init>(Landroidx/compose/foundation/gestures/g5;)V

    .line 42
    iput-object p1, p0, Landroidx/compose/foundation/gestures/g5;->l:Landroidx/compose/foundation/gestures/g5$c;

    .line 44
    new-instance p1, Landroidx/compose/foundation/gestures/f5;

    .line 46
    invoke-direct {p1, p0}, Landroidx/compose/foundation/gestures/f5;-><init>(Landroidx/compose/foundation/gestures/g5;)V

    .line 49
    iput-object p1, p0, Landroidx/compose/foundation/gestures/g5;->m:Lkotlin/jvm/functions/Function1;

    .line 51
    return-void
.end method

.method public static synthetic C(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/foundation/z4;->Default:Landroidx/compose/foundation/z4;

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/g5;->B(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private final G(J)J
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v6, 0x1

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    move-wide v2, p1

    .line 12
    invoke-static/range {v2 .. v7}, Landroidx/compose/ui/unit/d0;->g(JFFILjava/lang/Object;)J

    .line 15
    move-result-wide p1

    .line 16
    return-wide p1

    .line 17
    :cond_0
    move-wide v0, p1

    .line 18
    const/4 v4, 0x2

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/unit/d0;->g(JFFILjava/lang/Object;)J

    .line 25
    move-result-wide p1

    .line 26
    return-wide p1
.end method

.method private final H(J)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->l(J)F

    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method private final N(JF)J
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v6, 0x2

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    move-wide v2, p1

    .line 11
    move v4, p3

    .line 12
    invoke-static/range {v2 .. v7}, Landroidx/compose/ui/unit/d0;->g(JFFILjava/lang/Object;)J

    .line 15
    move-result-wide p1

    .line 16
    return-wide p1

    .line 17
    :cond_0
    move-wide v0, p1

    .line 18
    move v3, p3

    .line 19
    const/4 v4, 0x1

    .line 20
    const/4 v5, 0x0

    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/unit/d0;->g(JFFILjava/lang/Object;)J

    .line 25
    move-result-wide p1

    .line 26
    return-wide p1
.end method

.method public static synthetic d(Landroidx/compose/foundation/gestures/g5;Lo0/g;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/g5;->y(Landroidx/compose/foundation/gestures/g5;Lo0/g;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/foundation/gestures/g5;)Landroidx/compose/foundation/gestures/y2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/g5;->c:Landroidx/compose/foundation/gestures/y2;

    .line 3
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/foundation/gestures/g5;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/foundation/gestures/g5;->j:I

    .line 3
    return p0
.end method

.method public static final synthetic g(Landroidx/compose/foundation/gestures/g5;)Landroidx/compose/ui/input/nestedscroll/b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/g5;->f:Landroidx/compose/ui/input/nestedscroll/b;

    .line 3
    return-object p0
.end method

.method public static final synthetic h(Landroidx/compose/foundation/gestures/g5;)Landroidx/compose/foundation/gestures/g5$c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/g5;->l:Landroidx/compose/foundation/gestures/g5$c;

    .line 3
    return-object p0
.end method

.method public static final synthetic i(Landroidx/compose/foundation/gestures/g5;)Landroidx/compose/foundation/gestures/d4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/g5;->k:Landroidx/compose/foundation/gestures/d4;

    .line 3
    return-object p0
.end method

.method public static final synthetic j(Landroidx/compose/foundation/gestures/g5;)Landroidx/compose/foundation/f5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/g5;->b:Landroidx/compose/foundation/f5;

    .line 3
    return-object p0
.end method

.method public static final synthetic k(Landroidx/compose/foundation/gestures/g5;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/g5;->m:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object p0
.end method

.method public static final synthetic l(Landroidx/compose/foundation/gestures/g5;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/g5;->u()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic m(Landroidx/compose/foundation/gestures/g5;)Lkotlin/jvm/functions/Function0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/g5;->h:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object p0
.end method

.method public static final synthetic n(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/d4;JI)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/g5;->x(Landroidx/compose/foundation/gestures/d4;JI)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final synthetic o(Landroidx/compose/foundation/gestures/g5;I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/gestures/g5;->j:I

    .line 3
    return-void
.end method

.method public static final synthetic p(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/d4;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/g5;->k:Landroidx/compose/foundation/gestures/d4;

    .line 3
    return-void
.end method

.method public static final synthetic q(Landroidx/compose/foundation/gestures/g5;J)F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/g5;->H(J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic r(Landroidx/compose/foundation/gestures/g5;JF)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/g5;->N(JF)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private final s(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->a:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/g5;->I(J)F

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/g5;->z(F)F

    .line 10
    move-result p1

    .line 11
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/b5;->b(F)F

    .line 14
    move-result p1

    .line 15
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/g5;->z(F)F

    .line 18
    move-result p1

    .line 19
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/g5;->J(F)J

    .line 22
    move-result-wide p1

    .line 23
    return-wide p1
.end method

.method private final u()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->a:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->g()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->a:Landroidx/compose/foundation/gestures/b5;

    .line 11
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->l()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    return v0
.end method

.method private final x(Landroidx/compose/foundation/gestures/d4;JI)J
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->f:Landroidx/compose/ui/input/nestedscroll/b;

    .line 3
    invoke-virtual {v0, p2, p3, p4}, Landroidx/compose/ui/input/nestedscroll/b;->d(JI)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {p2, p3, v0, v1}, Lo0/g;->v(JJ)J

    .line 10
    move-result-wide p2

    .line 11
    invoke-virtual {p0, p2, p3}, Landroidx/compose/foundation/gestures/g5;->F(J)J

    .line 14
    move-result-wide v2

    .line 15
    invoke-virtual {p0, v2, v3}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 18
    move-result-wide v2

    .line 19
    invoke-virtual {p0, v2, v3}, Landroidx/compose/foundation/gestures/g5;->I(J)F

    .line 22
    move-result v2

    .line 23
    invoke-interface {p1, v2}, Landroidx/compose/foundation/gestures/d4;->f(F)F

    .line 26
    move-result p1

    .line 27
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/g5;->J(F)J

    .line 30
    move-result-wide v2

    .line 31
    invoke-virtual {p0, v2, v3}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 34
    move-result-wide v5

    .line 35
    iget-object p1, p0, Landroidx/compose/foundation/gestures/g5;->g:Landroidx/compose/foundation/gestures/t3;

    .line 37
    invoke-interface {p1, v5, v6}, Landroidx/compose/foundation/gestures/t3;->S1(J)V

    .line 40
    invoke-static {p2, p3, v5, v6}, Lo0/g;->v(JJ)J

    .line 43
    move-result-wide v7

    .line 44
    iget-object v4, p0, Landroidx/compose/foundation/gestures/g5;->f:Landroidx/compose/ui/input/nestedscroll/b;

    .line 46
    move v9, p4

    .line 47
    invoke-virtual/range {v4 .. v9}, Landroidx/compose/ui/input/nestedscroll/b;->b(JJI)J

    .line 50
    move-result-wide p1

    .line 51
    invoke-static {v0, v1, v5, v6}, Lo0/g;->w(JJ)J

    .line 54
    move-result-wide p3

    .line 55
    invoke-static {p3, p4, p1, p2}, Lo0/g;->w(JJ)J

    .line 58
    move-result-wide p1

    .line 59
    return-wide p1
.end method

.method private static final y(Landroidx/compose/foundation/gestures/g5;Lo0/g;)Lo0/g;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->k:Landroidx/compose/foundation/gestures/d4;

    .line 3
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 6
    move-result-wide v1

    .line 7
    iget p1, p0, Landroidx/compose/foundation/gestures/g5;->j:I

    .line 9
    invoke-direct {p0, v0, v1, v2, p1}, Landroidx/compose/foundation/gestures/g5;->x(Landroidx/compose/foundation/gestures/d4;JI)J

    .line 12
    move-result-wide p0

    .line 13
    invoke-static {p0, p1}, Lo0/g;->d(J)Lo0/g;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final A(J)J
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/g5;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/high16 v0, -0x40800000    # -1.0f

    .line 7
    invoke-static {p1, p2, v0}, Lo0/g;->y(JF)J

    .line 10
    move-result-wide p1

    .line 11
    :cond_0
    return-wide p1
.end method

.method public final B(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1    # Landroidx/compose/foundation/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/z4;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/foundation/gestures/m3;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->a:Landroidx/compose/foundation/gestures/b5;

    .line 3
    new-instance v1, Landroidx/compose/foundation/gestures/g5$e;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p2, v2}, Landroidx/compose/foundation/gestures/g5$e;-><init>(Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 9
    invoke-interface {v0, p1, v1, p3}, Landroidx/compose/foundation/gestures/b5;->c(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 15
    if-ne p1, p2, :cond_0

    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p1
.end method

.method public final D(Landroidx/compose/foundation/gestures/b5;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/b5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/g5;->a:Landroidx/compose/foundation/gestures/b5;

    .line 3
    return-void
.end method

.method public final E()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->a:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->a()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->b:Landroidx/compose/foundation/f5;

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-interface {v0}, Landroidx/compose/foundation/f5;->A()Z

    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, v1

    .line 20
    :goto_0
    if-eqz v0, :cond_1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    return v1

    .line 24
    :cond_2
    :goto_1
    const/4 v0, 0x1

    .line 25
    return v0
.end method

.method public final F(J)J
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v6, 0x1

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    move-wide v2, p1

    .line 12
    invoke-static/range {v2 .. v7}, Lo0/g;->i(JFFILjava/lang/Object;)J

    .line 15
    move-result-wide p1

    .line 16
    return-wide p1

    .line 17
    :cond_0
    move-wide v0, p1

    .line 18
    const/4 v4, 0x2

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-static/range {v0 .. v5}, Lo0/g;->i(JFFILjava/lang/Object;)J

    .line 25
    move-result-wide p1

    .line 26
    return-wide p1
.end method

.method public final I(J)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/16 v0, 0x20

    .line 9
    shr-long/2addr p1, v0

    .line 10
    :goto_0
    long-to-int p1, p1

    .line 11
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const-wide v0, 0xffffffffL

    .line 21
    and-long/2addr p1, v0

    .line 22
    goto :goto_0
.end method

.method public final J(F)J
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 4
    if-nez v1, :cond_0

    .line 6
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Lo0/g;->c()J

    .line 14
    move-result-wide v0

    .line 15
    return-wide v0

    .line 16
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 18
    sget-object v2, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 20
    const-wide v3, 0xffffffffL

    .line 25
    const/16 v5, 0x20

    .line 27
    if-ne v1, v2, :cond_1

    .line 29
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 32
    move-result p1

    .line 33
    int-to-long v1, p1

    .line 34
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 37
    move-result p1

    .line 38
    int-to-long v6, p1

    .line 39
    shl-long v0, v1, v5

    .line 41
    :goto_0
    and-long v2, v6, v3

    .line 43
    or-long/2addr v0, v2

    .line 44
    return-wide v0

    .line 45
    :cond_1
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 48
    move-result v0

    .line 49
    int-to-long v0, v0

    .line 50
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 53
    move-result p1

    .line 54
    int-to-long v6, p1

    .line 55
    shl-long/2addr v0, v5

    .line 56
    goto :goto_0
.end method

.method public final K(J)F
    .locals 5

    .prologue
    .line 1
    const-wide v0, 0xffffffffL

    .line 6
    and-long/2addr v0, p1

    .line 7
    long-to-int v0, v0

    .line 8
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 15
    move-result v1

    .line 16
    const/16 v2, 0x20

    .line 18
    shr-long/2addr p1, v2

    .line 19
    long-to-int p1, p1

    .line 20
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    move-result p2

    .line 24
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 27
    move-result p2

    .line 28
    float-to-double v1, v1

    .line 29
    float-to-double v3, p2

    .line 30
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->atan2(DD)D

    .line 33
    move-result-wide v1

    .line 34
    double-to-float p2, v1

    .line 35
    float-to-double v1, p2

    .line 36
    const-wide v3, 0x3fe921fb54442d18L    # 0.7853981633974483

    .line 41
    cmpl-double p2, v1, v3

    .line 43
    const/4 v1, 0x0

    .line 44
    if-ltz p2, :cond_1

    .line 46
    iget-object p1, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 48
    sget-object p2, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 50
    if-ne p1, p2, :cond_0

    .line 52
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    move-result p1

    .line 56
    return p1

    .line 57
    :cond_0
    return v1

    .line 58
    :cond_1
    iget-object p2, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 60
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 62
    if-ne p2, v0, :cond_2

    .line 64
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 67
    move-result p1

    .line 68
    return p1

    .line 69
    :cond_2
    return v1
.end method

.method public final L(F)J
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 4
    if-nez v1, :cond_0

    .line 6
    sget-object p1, Landroidx/compose/ui/unit/d0;->b:Landroidx/compose/ui/unit/d0$a;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Landroidx/compose/ui/unit/d0;->a()J

    .line 14
    move-result-wide v0

    .line 15
    return-wide v0

    .line 16
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 18
    sget-object v2, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 20
    if-ne v1, v2, :cond_1

    .line 22
    invoke-static {p1, v0}, Landroidx/compose/ui/unit/e0;->a(FF)J

    .line 25
    move-result-wide v0

    .line 26
    return-wide v0

    .line 27
    :cond_1
    invoke-static {v0, p1}, Landroidx/compose/ui/unit/e0;->a(FF)J

    .line 30
    move-result-wide v0

    .line 31
    return-wide v0
.end method

.method public final M(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;)Z
    .locals 2
    .param p1    # Landroidx/compose/foundation/gestures/b5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/input/nestedscroll/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->a:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 10
    iput-object p1, p0, Landroidx/compose/foundation/gestures/g5;->a:Landroidx/compose/foundation/gestures/b5;

    .line 12
    move p1, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    iput-object p3, p0, Landroidx/compose/foundation/gestures/g5;->b:Landroidx/compose/foundation/f5;

    .line 17
    iget-object p3, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 19
    if-eq p3, p2, :cond_1

    .line 21
    iput-object p2, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 23
    move p1, v1

    .line 24
    :cond_1
    iget-boolean p2, p0, Landroidx/compose/foundation/gestures/g5;->e:Z

    .line 26
    if-eq p2, p4, :cond_2

    .line 28
    iput-boolean p4, p0, Landroidx/compose/foundation/gestures/g5;->e:Z

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    move v1, p1

    .line 32
    :goto_1
    iput-object p5, p0, Landroidx/compose/foundation/gestures/g5;->c:Landroidx/compose/foundation/gestures/y2;

    .line 34
    iput-object p6, p0, Landroidx/compose/foundation/gestures/g5;->f:Landroidx/compose/ui/input/nestedscroll/b;

    .line 36
    return v1
.end method

.method public a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/unit/d0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/gestures/g5$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/g5$a;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/g5$a;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/g5$a;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/g5$a;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/foundation/gestures/g5$a;-><init>(Landroidx/compose/foundation/gestures/g5;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/gestures/g5$a;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/g5$a;->d:I

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v4, :cond_1

    .line 37
    iget-object p1, v0, Landroidx/compose/foundation/gestures/g5$a;->a:Ljava/lang/Object;

    .line 39
    check-cast p1, Lkotlin/jvm/internal/Ref$LongRef;

    .line 41
    :try_start_0
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    move-object v6, p0

    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    move-object p1, v0

    .line 48
    move-object v6, p0

    .line 49
    goto :goto_3

    .line 50
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p1

    .line 58
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 61
    new-instance v7, Lkotlin/jvm/internal/Ref$LongRef;

    .line 63
    invoke-direct {v7}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 66
    iput-wide p1, v7, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 68
    iput-boolean v4, p0, Landroidx/compose/foundation/gestures/g5;->i:Z

    .line 70
    :try_start_1
    sget-object p3, Landroidx/compose/foundation/z4;->Default:Landroidx/compose/foundation/z4;

    .line 72
    new-instance v5, Landroidx/compose/foundation/gestures/g5$b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 74
    const/4 v10, 0x0

    .line 75
    move-object v6, p0

    .line 76
    move-wide v8, p1

    .line 77
    :try_start_2
    invoke-direct/range {v5 .. v10}, Landroidx/compose/foundation/gestures/g5$b;-><init>(Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$LongRef;JLkotlin/coroutines/Continuation;)V

    .line 80
    iput-object v7, v0, Landroidx/compose/foundation/gestures/g5$a;->a:Ljava/lang/Object;

    .line 82
    iput v4, v0, Landroidx/compose/foundation/gestures/g5$a;->d:I

    .line 84
    invoke-virtual {p0, p3, v5, v0}, Landroidx/compose/foundation/gestures/g5;->B(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 88
    if-ne p1, v1, :cond_3

    .line 90
    return-object v1

    .line 91
    :cond_3
    move-object p1, v7

    .line 92
    :goto_1
    iput-boolean v3, v6, Landroidx/compose/foundation/gestures/g5;->i:Z

    .line 94
    iget-wide p1, p1, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 96
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 99
    move-result-object p1

    .line 100
    return-object p1

    .line 101
    :catchall_1
    move-exception v0

    .line 102
    :goto_2
    move-object p1, v0

    .line 103
    goto :goto_3

    .line 104
    :catchall_2
    move-exception v0

    .line 105
    move-object v6, p0

    .line 106
    goto :goto_2

    .line 107
    :goto_3
    iput-boolean v3, v6, Landroidx/compose/foundation/gestures/g5;->i:Z

    .line 109
    throw p1
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/g5;->i:Z

    .line 3
    return v0
.end method

.method public c(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->a:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->a()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/g;->c()J

    .line 17
    move-result-wide p1

    .line 18
    return-wide p1

    .line 19
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/g5;->s(J)J

    .line 22
    move-result-wide p1

    .line 23
    return-wide p1
.end method

.method public final t()Landroidx/compose/foundation/gestures/b5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->a:Landroidx/compose/foundation/gestures/b5;

    .line 3
    return-object v0
.end method

.method public final v()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->d:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final w(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p4    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    iget-object p3, p0, Landroidx/compose/foundation/gestures/g5;->c:Landroidx/compose/foundation/gestures/y2;

    .line 5
    invoke-static {p3}, Landroidx/compose/foundation/gestures/t4;->d(Landroidx/compose/foundation/gestures/y2;)Z

    .line 8
    move-result p3

    .line 9
    if-nez p3, :cond_0

    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/g5;->G(J)J

    .line 17
    move-result-wide p1

    .line 18
    new-instance p3, Landroidx/compose/foundation/gestures/g5$d;

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-direct {p3, p0, v0}, Landroidx/compose/foundation/gestures/g5$d;-><init>(Landroidx/compose/foundation/gestures/g5;Lkotlin/coroutines/Continuation;)V

    .line 24
    iget-object v0, p0, Landroidx/compose/foundation/gestures/g5;->b:Landroidx/compose/foundation/f5;

    .line 26
    if-eqz v0, :cond_2

    .line 28
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/g5;->u()Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 34
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/compose/foundation/f5;->D(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 37
    move-result-object p1

    .line 38
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 40
    if-ne p1, p2, :cond_1

    .line 42
    return-object p1

    .line 43
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    return-object p1

    .line 46
    :cond_2
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 49
    move-result-object p1

    .line 50
    invoke-interface {p3, p1, p4}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    move-result-object p1

    .line 54
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 56
    if-ne p1, p2, :cond_3

    .line 58
    return-object p1

    .line 59
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    return-object p1
.end method

.method public final z(F)F
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/g5;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, -0x1

    .line 6
    int-to-float v0, v0

    .line 7
    mul-float/2addr p1, v0

    .line 8
    :cond_0
    return p1
.end method

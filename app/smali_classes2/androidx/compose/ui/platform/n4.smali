.class public final Landroidx/compose/ui/platform/n4;
.super Ljava/lang/Object;
.source "RenderNodeLayer.android.kt"

# interfaces
.implements Landroidx/compose/ui/node/y1;
.implements Landroidx/compose/ui/layout/t;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x17
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/platform/n4$b;,
        Landroidx/compose/ui/platform/n4$c;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRenderNodeLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderNodeLayer.android.kt\nandroidx/compose/ui/platform/RenderNodeLayer\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,413:1\n65#2:414\n69#2:417\n60#3:415\n70#3:418\n85#3:421\n90#3:423\n23#4:416\n23#4:419\n54#5:420\n59#5:422\n1#6:424\n*S KotlinDebug\n*F\n+ 1 RenderNodeLayer.android.kt\nandroidx/compose/ui/platform/RenderNodeLayer\n*L\n203#1:414\n204#1:417\n203#1:415\n204#1:418\n217#1:421\n218#1:423\n203#1:416\n204#1:419\n217#1:420\n218#1:422\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0008\n\u0002\u0010\t\n\u0002\u0008\u0006\u0008\u0001\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00022<BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00128\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\u000c\u0008\u0007\u0012\u0008\u0008\u0008\u0012\u0004\u0008\u0008(\t\u0012\u0015\u0012\u0013\u0018\u00010\n\u00a2\u0006\u000c\u0008\u0007\u0012\u0008\u0008\u0008\u0012\u0004\u0008\u0008(\u000b\u0012\u0004\u0012\u00020\u000c0\u0005\u0012\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000c2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000c2\u0006\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010$\u001a\u00020\u000c2\u0006\u0010\u001b\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008$\u0010\"J\u000f\u0010%\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008%\u0010\u0013J!\u0010&\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u00062\u0008\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010(\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008(\u0010\u0013J\u000f\u0010)\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008)\u0010\u0013J\u001f\u0010,\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u001f\u00100\u001a\u00020\u000c2\u0006\u0010/\u001a\u00020.2\u0006\u0010+\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u00080\u00101JW\u00102\u001a\u00020\u000c28\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\u000c\u0008\u0007\u0012\u0008\u0008\u0008\u0012\u0004\u0008\u0008(\t\u0012\u0015\u0012\u0013\u0018\u00010\n\u00a2\u0006\u000c\u0008\u0007\u0012\u0008\u0008\u0008\u0012\u0004\u0008\u0008(\u000b\u0012\u0004\u0012\u00020\u000c0\u00052\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000eH\u0016\u00a2\u0006\u0004\u00082\u00103J\u0017\u00106\u001a\u00020\u000c2\u0006\u00105\u001a\u000204H\u0016\u00a2\u0006\u0004\u00086\u00107J\u0017\u00108\u001a\u00020\u000c2\u0006\u00105\u001a\u000204H\u0016\u00a2\u0006\u0004\u00088\u00107R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u00086\u00109\u001a\u0004\u0008:\u0010;RJ\u0010\r\u001a6\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\u000c\u0008\u0007\u0012\u0008\u0008\u0008\u0012\u0004\u0008\u0008(\t\u0012\u0015\u0012\u0013\u0018\u00010\n\u00a2\u0006\u000c\u0008\u0007\u0012\u0008\u0008\u0008\u0012\u0004\u0008\u0008(\u000b\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u0010>R$\u0010C\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u001c8\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008&\u0010@\"\u0004\u0008A\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0016\u0010I\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010@R\u0016\u0010K\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008J\u0010@R\u0018\u0010N\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010MR\u001a\u0010S\u001a\u0008\u0012\u0004\u0012\u00020P0O8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0014\u0010V\u001a\u00020T8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010UR\u0016\u0010Y\u001a\u00020W8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010XR\u0014\u0010\\\u001a\u00020P8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R\u0016\u0010_\u001a\u00020]8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010^R\"\u0010e\u001a\u00020`8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010a\u001a\u0004\u0008b\u0010c\"\u0004\u0008Z\u0010dR\"\u0010h\u001a\u00020\u001c8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010@\u001a\u0004\u0008f\u0010g\"\u0004\u0008H\u0010BR\u0014\u0010k\u001a\u00020i8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008E\u0010jR\u0014\u0010l\u001a\u00020i8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010jR\u0014\u0010n\u001a\u0002048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008<\u0010m\u00a8\u0006o"
    }
    d2 = {
        "Landroidx/compose/ui/platform/n4;",
        "Landroidx/compose/ui/node/y1;",
        "Landroidx/compose/ui/layout/t;",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "ownerView",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/graphics/z1;",
        "Lkotlin/ParameterName;",
        "name",
        "canvas",
        "Landroidx/compose/ui/graphics/layer/c;",
        "parentLayer",
        "",
        "drawBlock",
        "Lkotlin/Function0;",
        "invalidateParentLayer",
        "<init>",
        "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V",
        "w",
        "()V",
        "t",
        "(Landroidx/compose/ui/graphics/z1;)V",
        "Landroidx/compose/ui/graphics/e5;",
        "scope",
        "n",
        "(Landroidx/compose/ui/graphics/e5;)V",
        "Lo0/g;",
        "position",
        "",
        "m",
        "(J)Z",
        "Landroidx/compose/ui/unit/v;",
        "size",
        "k",
        "(J)V",
        "Landroidx/compose/ui/unit/r;",
        "q",
        "invalidate",
        "d",
        "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V",
        "r",
        "destroy",
        "point",
        "inverse",
        "j",
        "(JZ)J",
        "Lo0/e;",
        "rect",
        "h",
        "(Lo0/e;Z)V",
        "c",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/ui/graphics/v3;",
        "matrix",
        "a",
        "([F)V",
        "p",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "u",
        "()Landroidx/compose/ui/platform/AndroidComposeView;",
        "b",
        "Lkotlin/jvm/functions/Function2;",
        "Lkotlin/jvm/functions/Function0;",
        "value",
        "Z",
        "v",
        "(Z)V",
        "isDirty",
        "Landroidx/compose/ui/platform/b3;",
        "e",
        "Landroidx/compose/ui/platform/b3;",
        "outlineResolver",
        "f",
        "isDestroyed",
        "g",
        "drawnWithZ",
        "Landroidx/compose/ui/graphics/a4;",
        "Landroidx/compose/ui/graphics/a4;",
        "softwareLayerPaint",
        "Landroidx/compose/ui/platform/r2;",
        "Landroidx/compose/ui/platform/u1;",
        "i",
        "Landroidx/compose/ui/platform/r2;",
        "matrixCache",
        "Landroidx/compose/ui/graphics/a2;",
        "Landroidx/compose/ui/graphics/a2;",
        "canvasHolder",
        "Landroidx/compose/ui/graphics/s5;",
        "J",
        "transformOrigin",
        "l",
        "Landroidx/compose/ui/platform/u1;",
        "renderNode",
        "",
        "I",
        "mutatedFields",
        "",
        "F",
        "o",
        "()F",
        "(F)V",
        "frameRate",
        "s",
        "()Z",
        "isFrameRateFromParent",
        "",
        "()J",
        "layerId",
        "ownerViewId",
        "()[F",
        "underlyingMatrix",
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
        "SMAP\nRenderNodeLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderNodeLayer.android.kt\nandroidx/compose/ui/platform/RenderNodeLayer\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,413:1\n65#2:414\n69#2:417\n60#3:415\n70#3:418\n85#3:421\n90#3:423\n23#4:416\n23#4:419\n54#5:420\n59#5:422\n1#6:424\n*S KotlinDebug\n*F\n+ 1 RenderNodeLayer.android.kt\nandroidx/compose/ui/platform/RenderNodeLayer\n*L\n203#1:414\n204#1:417\n203#1:415\n204#1:418\n217#1:421\n218#1:423\n203#1:416\n204#1:419\n217#1:420\n218#1:422\n*E\n"
    }
.end annotation


# static fields
.field public static final p:Landroidx/compose/ui/platform/n4$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final q:I = 0x8

.field private static final r:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/platform/u1;",
            "Landroid/graphics/Matrix;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/compose/ui/platform/AndroidComposeView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/graphics/z1;",
            "-",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Lkotlin/jvm/functions/Function0;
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

.field private d:Z

.field private final e:Landroidx/compose/ui/platform/b3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Z

.field private g:Z

.field private h:Landroidx/compose/ui/graphics/a4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final i:Landroidx/compose/ui/platform/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/ui/platform/r2<",
            "Landroidx/compose/ui/platform/u1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/ui/graphics/a2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:J

.field private final l:Landroidx/compose/ui/platform/u1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private m:I

.field private n:F

.field private o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/platform/n4$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/platform/n4;->p:Landroidx/compose/ui/platform/n4$b;

    .line 8
    sget-object v0, Landroidx/compose/ui/platform/n4$a;->b:Landroidx/compose/ui/platform/n4$a;

    .line 10
    sput-object v0, Landroidx/compose/ui/platform/n4;->r:Lkotlin/jvm/functions/Function2;

    .line 12
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/platform/AndroidComposeView;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/platform/AndroidComposeView;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/graphics/z1;",
            "-",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/n4;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/platform/n4;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/ui/platform/n4;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    new-instance p2, Landroidx/compose/ui/platform/b3;

    .line 12
    invoke-direct {p2}, Landroidx/compose/ui/platform/b3;-><init>()V

    .line 15
    iput-object p2, p0, Landroidx/compose/ui/platform/n4;->e:Landroidx/compose/ui/platform/b3;

    .line 17
    new-instance p2, Landroidx/compose/ui/platform/r2;

    .line 19
    sget-object p3, Landroidx/compose/ui/platform/n4;->r:Lkotlin/jvm/functions/Function2;

    .line 21
    invoke-direct {p2, p3}, Landroidx/compose/ui/platform/r2;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 24
    iput-object p2, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 26
    new-instance p2, Landroidx/compose/ui/graphics/a2;

    .line 28
    invoke-direct {p2}, Landroidx/compose/ui/graphics/a2;-><init>()V

    .line 31
    iput-object p2, p0, Landroidx/compose/ui/platform/n4;->j:Landroidx/compose/ui/graphics/a2;

    .line 33
    sget-object p2, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 35
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 41
    move-result-wide p2

    .line 42
    iput-wide p2, p0, Landroidx/compose/ui/platform/n4;->k:J

    .line 44
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 46
    const/16 p3, 0x1d

    .line 48
    if-lt p2, p3, :cond_0

    .line 50
    new-instance p2, Landroidx/compose/ui/platform/l4;

    .line 52
    invoke-direct {p2, p1}, Landroidx/compose/ui/platform/l4;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;)V

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    new-instance p2, Landroidx/compose/ui/platform/j3;

    .line 58
    invoke-direct {p2, p1}, Landroidx/compose/ui/platform/j3;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;)V

    .line 61
    :goto_0
    const/4 p1, 0x1

    .line 62
    invoke-interface {p2, p1}, Landroidx/compose/ui/platform/u1;->N(Z)Z

    .line 65
    const/4 p1, 0x0

    .line 66
    invoke-interface {p2, p1}, Landroidx/compose/ui/platform/u1;->l(Z)V

    .line 69
    iput-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 71
    return-void
.end method

.method private final t(Landroidx/compose/ui/graphics/z1;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/platform/u1;->M()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 11
    invoke-interface {v0}, Landroidx/compose/ui/platform/u1;->d()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void

    .line 19
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->e:Landroidx/compose/ui/platform/b3;

    .line 21
    invoke-virtual {v0, p1}, Landroidx/compose/ui/platform/b3;->a(Landroidx/compose/ui/graphics/z1;)V

    .line 24
    return-void
.end method

.method private final v(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/n4;->d:Z

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    iput-boolean p1, p0, Landroidx/compose/ui/platform/n4;->d:Z

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 9
    invoke-virtual {v0, p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->B2(Landroidx/compose/ui/node/y1;Z)V

    .line 12
    :cond_0
    return-void
.end method

.method private final w()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/platform/a6;->a:Landroidx/compose/ui/platform/a6;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/a6;->a(Landroidx/compose/ui/platform/AndroidComposeView;)V

    .line 8
    return-void
.end method


# virtual methods
.method public a([F)V
    .locals 2
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/r2;->b(Ljava/lang/Object;)[F

    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1, v0}, Landroidx/compose/ui/graphics/v3;->w([F[F)V

    .line 12
    return-void
.end method

.method public b()[F
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/r2;->b(Ljava/lang/Object;)[F

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public c(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/graphics/z1;",
            "-",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/r2;->h()V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/n4;->v(Z)V

    .line 10
    iput-boolean v0, p0, Landroidx/compose/ui/platform/n4;->f:Z

    .line 12
    iput-boolean v0, p0, Landroidx/compose/ui/platform/n4;->g:Z

    .line 14
    sget-object v0, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 22
    move-result-wide v0

    .line 23
    iput-wide v0, p0, Landroidx/compose/ui/platform/n4;->k:J

    .line 25
    iput-object p1, p0, Landroidx/compose/ui/platform/n4;->b:Lkotlin/jvm/functions/Function2;

    .line 27
    iput-object p2, p0, Landroidx/compose/ui/platform/n4;->c:Lkotlin/jvm/functions/Function0;

    .line 29
    return-void
.end method

.method public d(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 7
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/graphics/h0;->e(Landroidx/compose/ui/graphics/z1;)Landroid/graphics/Canvas;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 8
    move-result p2

    .line 9
    const/4 v6, 0x0

    .line 10
    if-eqz p2, :cond_3

    .line 12
    invoke-virtual {p0}, Landroidx/compose/ui/platform/n4;->r()V

    .line 15
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 17
    invoke-interface {p2}, Landroidx/compose/ui/platform/u1;->c0()F

    .line 20
    move-result p2

    .line 21
    const/4 v1, 0x0

    .line 22
    cmpl-float p2, p2, v1

    .line 24
    if-lez p2, :cond_0

    .line 26
    const/4 v6, 0x1

    .line 27
    :cond_0
    iput-boolean v6, p0, Landroidx/compose/ui/platform/n4;->g:Z

    .line 29
    if-eqz v6, :cond_1

    .line 31
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->A()V

    .line 34
    :cond_1
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 36
    invoke-interface {p2, v0}, Landroidx/compose/ui/platform/u1;->j(Landroid/graphics/Canvas;)V

    .line 39
    iget-boolean p2, p0, Landroidx/compose/ui/platform/n4;->g:Z

    .line 41
    if-eqz p2, :cond_2

    .line 43
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->p()V

    .line 46
    :cond_2
    return-void

    .line 47
    :cond_3
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 49
    invoke-interface {p2}, Landroidx/compose/ui/platform/u1;->H()I

    .line 52
    move-result p2

    .line 53
    int-to-float v1, p2

    .line 54
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 56
    invoke-interface {p2}, Landroidx/compose/ui/platform/u1;->e()I

    .line 59
    move-result p2

    .line 60
    int-to-float v2, p2

    .line 61
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 63
    invoke-interface {p2}, Landroidx/compose/ui/platform/u1;->G()I

    .line 66
    move-result p2

    .line 67
    int-to-float v3, p2

    .line 68
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 70
    invoke-interface {p2}, Landroidx/compose/ui/platform/u1;->b()I

    .line 73
    move-result p2

    .line 74
    int-to-float v4, p2

    .line 75
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 77
    invoke-interface {p2}, Landroidx/compose/ui/platform/u1;->getAlpha()F

    .line 80
    move-result p2

    .line 81
    const/high16 v5, 0x3f800000    # 1.0f

    .line 83
    cmpg-float p2, p2, v5

    .line 85
    if-gez p2, :cond_5

    .line 87
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->h:Landroidx/compose/ui/graphics/a4;

    .line 89
    if-nez p2, :cond_4

    .line 91
    new-instance p2, Landroidx/compose/ui/graphics/t0;

    .line 93
    invoke-direct {p2}, Landroidx/compose/ui/graphics/t0;-><init>()V

    .line 96
    iput-object p2, p0, Landroidx/compose/ui/platform/n4;->h:Landroidx/compose/ui/graphics/a4;

    .line 98
    :cond_4
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 100
    invoke-interface {v5}, Landroidx/compose/ui/platform/u1;->getAlpha()F

    .line 103
    move-result v5

    .line 104
    invoke-interface {p2, v5}, Landroidx/compose/ui/graphics/a4;->setAlpha(F)V

    .line 107
    invoke-static {p2}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 110
    move-result-object v5

    .line 111
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;)I

    .line 114
    goto :goto_0

    .line 115
    :cond_5
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 118
    :goto_0
    invoke-interface {p1, v1, v2}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 121
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 123
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 125
    invoke-virtual {p2, v0}, Landroidx/compose/ui/platform/r2;->b(Ljava/lang/Object;)[F

    .line 128
    move-result-object p2

    .line 129
    invoke-interface {p1, p2}, Landroidx/compose/ui/graphics/z1;->J([F)V

    .line 132
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/n4;->t(Landroidx/compose/ui/graphics/z1;)V

    .line 135
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->b:Lkotlin/jvm/functions/Function2;

    .line 137
    if-eqz p2, :cond_6

    .line 139
    const/4 v0, 0x0

    .line 140
    invoke-interface {p2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    :cond_6
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 146
    invoke-direct {p0, v6}, Landroidx/compose/ui/platform/n4;->v(Z)V

    .line 149
    return-void
.end method

.method public destroy()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/platform/u1;->a()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 11
    invoke-interface {v0}, Landroidx/compose/ui/platform/u1;->c()V

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Landroidx/compose/ui/platform/n4;->b:Lkotlin/jvm/functions/Function2;

    .line 17
    iput-object v0, p0, Landroidx/compose/ui/platform/n4;->c:Lkotlin/jvm/functions/Function0;

    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Landroidx/compose/ui/platform/n4;->f:Z

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/n4;->v(Z)V

    .line 26
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 28
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->K2()V

    .line 31
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 33
    invoke-virtual {v0, p0}, Landroidx/compose/ui/platform/AndroidComposeView;->H2(Landroidx/compose/ui/node/y1;)Z

    .line 36
    return-void
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/platform/u1;->i()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public f(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/platform/n4;->o:Z

    .line 3
    return-void
.end method

.method public g()J
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 9
    invoke-static {v0}, Landroidx/compose/ui/graphics/o0;->a(Landroid/view/View;)J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0

    .line 14
    :cond_0
    const-wide/16 v0, -0x1

    .line 16
    return-wide v0
.end method

.method public h(Lo0/e;Z)V
    .locals 1
    .param p1    # Lo0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 7
    invoke-virtual {p2, v0, p1}, Landroidx/compose/ui/platform/r2;->f(Ljava/lang/Object;Lo0/e;)V

    .line 10
    return-void

    .line 11
    :cond_0
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 13
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 15
    invoke-virtual {p2, v0, p1}, Landroidx/compose/ui/platform/r2;->d(Ljava/lang/Object;Lo0/e;)V

    .line 18
    return-void
.end method

.method public invalidate()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/n4;->d:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/compose/ui/platform/n4;->f:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/n4;->v(Z)V

    .line 18
    :cond_0
    return-void
.end method

.method public j(JZ)J
    .locals 1

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    iget-object p3, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 7
    invoke-virtual {p3, v0, p1, p2}, Landroidx/compose/ui/platform/r2;->g(Ljava/lang/Object;J)J

    .line 10
    move-result-wide p1

    .line 11
    return-wide p1

    .line 12
    :cond_0
    iget-object p3, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 14
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 16
    invoke-virtual {p3, v0, p1, p2}, Landroidx/compose/ui/platform/r2;->e(Ljava/lang/Object;J)J

    .line 19
    move-result-wide p1

    .line 20
    return-wide p1
.end method

.method public k(J)V
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v0, p1, v0

    .line 5
    long-to-int v0, v0

    .line 6
    const-wide v1, 0xffffffffL

    .line 11
    and-long/2addr p1, v1

    .line 12
    long-to-int p1, p1

    .line 13
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 15
    iget-wide v1, p0, Landroidx/compose/ui/platform/n4;->k:J

    .line 17
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/s5;->k(J)F

    .line 20
    move-result v1

    .line 21
    int-to-float v2, v0

    .line 22
    mul-float/2addr v1, v2

    .line 23
    invoke-interface {p2, v1}, Landroidx/compose/ui/platform/u1;->Q(F)V

    .line 26
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 28
    iget-wide v1, p0, Landroidx/compose/ui/platform/n4;->k:J

    .line 30
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/s5;->l(J)F

    .line 33
    move-result v1

    .line 34
    int-to-float v2, p1

    .line 35
    mul-float/2addr v1, v2

    .line 36
    invoke-interface {p2, v1}, Landroidx/compose/ui/platform/u1;->R(F)V

    .line 39
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 41
    invoke-interface {p2}, Landroidx/compose/ui/platform/u1;->H()I

    .line 44
    move-result v1

    .line 45
    iget-object v2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 47
    invoke-interface {v2}, Landroidx/compose/ui/platform/u1;->e()I

    .line 50
    move-result v2

    .line 51
    iget-object v3, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 53
    invoke-interface {v3}, Landroidx/compose/ui/platform/u1;->H()I

    .line 56
    move-result v3

    .line 57
    add-int/2addr v3, v0

    .line 58
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 60
    invoke-interface {v0}, Landroidx/compose/ui/platform/u1;->e()I

    .line 63
    move-result v0

    .line 64
    add-int/2addr v0, p1

    .line 65
    invoke-interface {p2, v1, v2, v3, v0}, Landroidx/compose/ui/platform/u1;->W(IIII)Z

    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_0

    .line 71
    iget-object p1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 73
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->e:Landroidx/compose/ui/platform/b3;

    .line 75
    invoke-virtual {p2}, Landroidx/compose/ui/platform/b3;->b()Landroid/graphics/Outline;

    .line 78
    move-result-object p2

    .line 79
    invoke-interface {p1, p2}, Landroidx/compose/ui/platform/u1;->S(Landroid/graphics/Outline;)V

    .line 82
    invoke-virtual {p0}, Landroidx/compose/ui/platform/n4;->invalidate()V

    .line 85
    iget-object p1, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 87
    invoke-virtual {p1}, Landroidx/compose/ui/platform/r2;->c()V

    .line 90
    :cond_0
    return-void
.end method

.method public l(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/n4;->n:F

    .line 3
    return-void
.end method

.method public m(J)Z
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v0, p1, v0

    .line 5
    long-to-int v0, v0

    .line 6
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v0

    .line 10
    const-wide v1, 0xffffffffL

    .line 15
    and-long/2addr v1, p1

    .line 16
    long-to-int v1, v1

    .line 17
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 23
    invoke-interface {v2}, Landroidx/compose/ui/platform/u1;->d()Z

    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x1

    .line 28
    if-eqz v2, :cond_1

    .line 30
    const/4 p1, 0x0

    .line 31
    cmpg-float p2, p1, v0

    .line 33
    if-gtz p2, :cond_0

    .line 35
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 37
    invoke-interface {p2}, Landroidx/compose/ui/platform/u1;->getWidth()I

    .line 40
    move-result p2

    .line 41
    int-to-float p2, p2

    .line 42
    cmpg-float p2, v0, p2

    .line 44
    if-gez p2, :cond_0

    .line 46
    cmpg-float p1, p1, v1

    .line 48
    if-gtz p1, :cond_0

    .line 50
    iget-object p1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 52
    invoke-interface {p1}, Landroidx/compose/ui/platform/u1;->getHeight()I

    .line 55
    move-result p1

    .line 56
    int-to-float p1, p1

    .line 57
    cmpg-float p1, v1, p1

    .line 59
    if-gez p1, :cond_0

    .line 61
    return v3

    .line 62
    :cond_0
    const/4 p1, 0x0

    .line 63
    return p1

    .line 64
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 66
    invoke-interface {v0}, Landroidx/compose/ui/platform/u1;->M()Z

    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_2

    .line 72
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->e:Landroidx/compose/ui/platform/b3;

    .line 74
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/platform/b3;->f(J)Z

    .line 77
    move-result p1

    .line 78
    return p1

    .line 79
    :cond_2
    return v3
.end method

.method public n(Landroidx/compose/ui/graphics/e5;)V
    .locals 13
    .param p1    # Landroidx/compose/ui/graphics/e5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->w()I

    .line 4
    move-result v0

    .line 5
    iget v1, p0, Landroidx/compose/ui/platform/n4;->m:I

    .line 7
    or-int/2addr v0, v1

    .line 8
    and-int/lit16 v1, v0, 0x1000

    .line 10
    if-eqz v1, :cond_0

    .line 12
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->b8()J

    .line 15
    move-result-wide v2

    .line 16
    iput-wide v2, p0, Landroidx/compose/ui/platform/n4;->k:J

    .line 18
    :cond_0
    iget-object v2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 20
    invoke-interface {v2}, Landroidx/compose/ui/platform/u1;->M()Z

    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x1

    .line 25
    const/4 v4, 0x0

    .line 26
    if-eqz v2, :cond_1

    .line 28
    iget-object v2, p0, Landroidx/compose/ui/platform/n4;->e:Landroidx/compose/ui/platform/b3;

    .line 30
    invoke-virtual {v2}, Landroidx/compose/ui/platform/b3;->e()Z

    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_1

    .line 36
    move v2, v3

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move v2, v4

    .line 39
    :goto_0
    and-int/lit8 v5, v0, 0x1

    .line 41
    if-eqz v5, :cond_2

    .line 43
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 45
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->C()F

    .line 48
    move-result v6

    .line 49
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->A(F)V

    .line 52
    :cond_2
    and-int/lit8 v5, v0, 0x2

    .line 54
    if-eqz v5, :cond_3

    .line 56
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 58
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->I()F

    .line 61
    move-result v6

    .line 62
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->D(F)V

    .line 65
    :cond_3
    and-int/lit8 v5, v0, 0x4

    .line 67
    if-eqz v5, :cond_4

    .line 69
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 71
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->getAlpha()F

    .line 74
    move-result v6

    .line 75
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->setAlpha(F)V

    .line 78
    :cond_4
    and-int/lit8 v5, v0, 0x8

    .line 80
    if-eqz v5, :cond_5

    .line 82
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 84
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->v()F

    .line 87
    move-result v6

    .line 88
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->F(F)V

    .line 91
    :cond_5
    and-int/lit8 v5, v0, 0x10

    .line 93
    if-eqz v5, :cond_6

    .line 95
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 97
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->u()F

    .line 100
    move-result v6

    .line 101
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->n(F)V

    .line 104
    :cond_6
    and-int/lit8 v5, v0, 0x20

    .line 106
    if-eqz v5, :cond_7

    .line 108
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 110
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->f0()F

    .line 113
    move-result v6

    .line 114
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->o(F)V

    .line 117
    :cond_7
    and-int/lit8 v5, v0, 0x40

    .line 119
    if-eqz v5, :cond_8

    .line 121
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 123
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->k0()J

    .line 126
    move-result-wide v6

    .line 127
    invoke-static {v6, v7}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 130
    move-result v6

    .line 131
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->Z(I)V

    .line 134
    :cond_8
    and-int/lit16 v5, v0, 0x80

    .line 136
    if-eqz v5, :cond_9

    .line 138
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 140
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->N()J

    .line 143
    move-result-wide v6

    .line 144
    invoke-static {v6, v7}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 147
    move-result v6

    .line 148
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->b0(I)V

    .line 151
    :cond_9
    and-int/lit16 v5, v0, 0x400

    .line 153
    if-eqz v5, :cond_a

    .line 155
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 157
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->y()F

    .line 160
    move-result v6

    .line 161
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->t(F)V

    .line 164
    :cond_a
    and-int/lit16 v5, v0, 0x100

    .line 166
    if-eqz v5, :cond_b

    .line 168
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 170
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->E()F

    .line 173
    move-result v6

    .line 174
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->r(F)V

    .line 177
    :cond_b
    and-int/lit16 v5, v0, 0x200

    .line 179
    if-eqz v5, :cond_c

    .line 181
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 183
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->x()F

    .line 186
    move-result v6

    .line 187
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->s(F)V

    .line 190
    :cond_c
    and-int/lit16 v5, v0, 0x800

    .line 192
    if-eqz v5, :cond_d

    .line 194
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 196
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->p()F

    .line 199
    move-result v6

    .line 200
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->q(F)V

    .line 203
    :cond_d
    if-eqz v1, :cond_e

    .line 205
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 207
    iget-wide v5, p0, Landroidx/compose/ui/platform/n4;->k:J

    .line 209
    invoke-static {v5, v6}, Landroidx/compose/ui/graphics/s5;->k(J)F

    .line 212
    move-result v5

    .line 213
    iget-object v6, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 215
    invoke-interface {v6}, Landroidx/compose/ui/platform/u1;->getWidth()I

    .line 218
    move-result v6

    .line 219
    int-to-float v6, v6

    .line 220
    mul-float/2addr v5, v6

    .line 221
    invoke-interface {v1, v5}, Landroidx/compose/ui/platform/u1;->Q(F)V

    .line 224
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 226
    iget-wide v5, p0, Landroidx/compose/ui/platform/n4;->k:J

    .line 228
    invoke-static {v5, v6}, Landroidx/compose/ui/graphics/s5;->l(J)F

    .line 231
    move-result v5

    .line 232
    iget-object v6, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 234
    invoke-interface {v6}, Landroidx/compose/ui/platform/u1;->getHeight()I

    .line 237
    move-result v6

    .line 238
    int-to-float v6, v6

    .line 239
    mul-float/2addr v5, v6

    .line 240
    invoke-interface {v1, v5}, Landroidx/compose/ui/platform/u1;->R(F)V

    .line 243
    :cond_e
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->d()Z

    .line 246
    move-result v1

    .line 247
    if-eqz v1, :cond_f

    .line 249
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->w4()Landroidx/compose/ui/graphics/j5;

    .line 252
    move-result-object v1

    .line 253
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 256
    move-result-object v5

    .line 257
    if-eq v1, v5, :cond_f

    .line 259
    move v9, v3

    .line 260
    goto :goto_1

    .line 261
    :cond_f
    move v9, v4

    .line 262
    :goto_1
    and-int/lit16 v1, v0, 0x6000

    .line 264
    if-eqz v1, :cond_11

    .line 266
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 268
    invoke-interface {v1, v9}, Landroidx/compose/ui/platform/u1;->T(Z)V

    .line 271
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 273
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->d()Z

    .line 276
    move-result v5

    .line 277
    if-eqz v5, :cond_10

    .line 279
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->w4()Landroidx/compose/ui/graphics/j5;

    .line 282
    move-result-object v5

    .line 283
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 286
    move-result-object v6

    .line 287
    if-ne v5, v6, :cond_10

    .line 289
    move v5, v3

    .line 290
    goto :goto_2

    .line 291
    :cond_10
    move v5, v4

    .line 292
    :goto_2
    invoke-interface {v1, v5}, Landroidx/compose/ui/platform/u1;->l(Z)V

    .line 295
    :cond_11
    const/high16 v1, 0x20000

    .line 297
    and-int/2addr v1, v0

    .line 298
    if-eqz v1, :cond_12

    .line 300
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 302
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->m()Landroidx/compose/ui/graphics/x4;

    .line 305
    move-result-object v5

    .line 306
    invoke-interface {v1, v5}, Landroidx/compose/ui/platform/u1;->B(Landroidx/compose/ui/graphics/x4;)V

    .line 309
    :cond_12
    const/high16 v1, 0x40000

    .line 311
    and-int/2addr v1, v0

    .line 312
    if-eqz v1, :cond_13

    .line 314
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 316
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->g()Landroidx/compose/ui/graphics/i2;

    .line 319
    move-result-object v5

    .line 320
    invoke-interface {v1, v5}, Landroidx/compose/ui/platform/u1;->k(Landroidx/compose/ui/graphics/i2;)V

    .line 323
    :cond_13
    const/high16 v1, 0x80000

    .line 325
    and-int/2addr v1, v0

    .line 326
    if-eqz v1, :cond_14

    .line 328
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 330
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->h()I

    .line 333
    move-result v5

    .line 334
    invoke-interface {v1, v5}, Landroidx/compose/ui/platform/u1;->f(I)V

    .line 337
    :cond_14
    const v1, 0x8000

    .line 340
    and-int/2addr v1, v0

    .line 341
    if-eqz v1, :cond_15

    .line 343
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 345
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->V()I

    .line 348
    move-result v5

    .line 349
    invoke-interface {v1, v5}, Landroidx/compose/ui/platform/u1;->K(I)V

    .line 352
    :cond_15
    iget-object v6, p0, Landroidx/compose/ui/platform/n4;->e:Landroidx/compose/ui/platform/b3;

    .line 354
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->z()Landroidx/compose/ui/graphics/y3;

    .line 357
    move-result-object v7

    .line 358
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->getAlpha()F

    .line 361
    move-result v8

    .line 362
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->f0()F

    .line 365
    move-result v10

    .line 366
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->e()J

    .line 369
    move-result-wide v11

    .line 370
    invoke-virtual/range {v6 .. v12}, Landroidx/compose/ui/platform/b3;->h(Landroidx/compose/ui/graphics/y3;FZFJ)Z

    .line 373
    move-result v1

    .line 374
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->e:Landroidx/compose/ui/platform/b3;

    .line 376
    invoke-virtual {v5}, Landroidx/compose/ui/platform/b3;->c()Z

    .line 379
    move-result v5

    .line 380
    if-eqz v5, :cond_16

    .line 382
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 384
    iget-object v6, p0, Landroidx/compose/ui/platform/n4;->e:Landroidx/compose/ui/platform/b3;

    .line 386
    invoke-virtual {v6}, Landroidx/compose/ui/platform/b3;->b()Landroid/graphics/Outline;

    .line 389
    move-result-object v6

    .line 390
    invoke-interface {v5, v6}, Landroidx/compose/ui/platform/u1;->S(Landroid/graphics/Outline;)V

    .line 393
    :cond_16
    if-eqz v9, :cond_17

    .line 395
    iget-object v5, p0, Landroidx/compose/ui/platform/n4;->e:Landroidx/compose/ui/platform/b3;

    .line 397
    invoke-virtual {v5}, Landroidx/compose/ui/platform/b3;->e()Z

    .line 400
    move-result v5

    .line 401
    if-nez v5, :cond_17

    .line 403
    goto :goto_3

    .line 404
    :cond_17
    move v3, v4

    .line 405
    :goto_3
    if-ne v2, v3, :cond_19

    .line 407
    if-eqz v3, :cond_18

    .line 409
    if-eqz v1, :cond_18

    .line 411
    goto :goto_4

    .line 412
    :cond_18
    invoke-direct {p0}, Landroidx/compose/ui/platform/n4;->w()V

    .line 415
    goto :goto_5

    .line 416
    :cond_19
    :goto_4
    invoke-virtual {p0}, Landroidx/compose/ui/platform/n4;->invalidate()V

    .line 419
    :goto_5
    iget-boolean v1, p0, Landroidx/compose/ui/platform/n4;->g:Z

    .line 421
    if-nez v1, :cond_1a

    .line 423
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 425
    invoke-interface {v1}, Landroidx/compose/ui/platform/u1;->c0()F

    .line 428
    move-result v1

    .line 429
    const/4 v2, 0x0

    .line 430
    cmpl-float v1, v1, v2

    .line 432
    if-lez v1, :cond_1a

    .line 434
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->c:Lkotlin/jvm/functions/Function0;

    .line 436
    if-eqz v1, :cond_1a

    .line 438
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 441
    :cond_1a
    and-int/lit16 v0, v0, 0x1f1b

    .line 443
    if-eqz v0, :cond_1b

    .line 445
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 447
    invoke-virtual {v0}, Landroidx/compose/ui/platform/r2;->c()V

    .line 450
    :cond_1b
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->w()I

    .line 453
    move-result p1

    .line 454
    iput p1, p0, Landroidx/compose/ui/platform/n4;->m:I

    .line 456
    return-void
.end method

.method public o()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/n4;->n:F

    .line 3
    return v0
.end method

.method public p([F)V
    .locals 2
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/r2;->a(Ljava/lang/Object;)[F

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-static {p1, v0}, Landroidx/compose/ui/graphics/v3;->w([F[F)V

    .line 14
    :cond_0
    return-void
.end method

.method public q(J)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/platform/u1;->H()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 9
    invoke-interface {v1}, Landroidx/compose/ui/platform/u1;->e()I

    .line 12
    move-result v1

    .line 13
    const/16 v2, 0x20

    .line 15
    shr-long v2, p1, v2

    .line 17
    long-to-int v2, v2

    .line 18
    const-wide v3, 0xffffffffL

    .line 23
    and-long/2addr p1, v3

    .line 24
    long-to-int p1, p1

    .line 25
    if-ne v0, v2, :cond_1

    .line 27
    if-eq v1, p1, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void

    .line 31
    :cond_1
    :goto_0
    if-eq v0, v2, :cond_2

    .line 33
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 35
    sub-int/2addr v2, v0

    .line 36
    invoke-interface {p2, v2}, Landroidx/compose/ui/platform/u1;->P(I)V

    .line 39
    :cond_2
    if-eq v1, p1, :cond_3

    .line 41
    iget-object p2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 43
    sub-int/2addr p1, v1

    .line 44
    invoke-interface {p2, p1}, Landroidx/compose/ui/platform/u1;->w(I)V

    .line 47
    :cond_3
    invoke-direct {p0}, Landroidx/compose/ui/platform/n4;->w()V

    .line 50
    iget-object p1, p0, Landroidx/compose/ui/platform/n4;->i:Landroidx/compose/ui/platform/r2;

    .line 52
    invoke-virtual {p1}, Landroidx/compose/ui/platform/r2;->c()V

    .line 55
    return-void
.end method

.method public r()V
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/n4;->d:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 7
    invoke-interface {v0}, Landroidx/compose/ui/platform/u1;->a()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 17
    invoke-interface {v0}, Landroidx/compose/ui/platform/u1;->M()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 23
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->e:Landroidx/compose/ui/platform/b3;

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/platform/b3;->e()Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_2

    .line 31
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->e:Landroidx/compose/ui/platform/b3;

    .line 33
    invoke-virtual {v0}, Landroidx/compose/ui/platform/b3;->d()Landroidx/compose/ui/graphics/d4;

    .line 36
    move-result-object v0

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    const/4 v0, 0x0

    .line 39
    :goto_1
    iget-object v1, p0, Landroidx/compose/ui/platform/n4;->b:Lkotlin/jvm/functions/Function2;

    .line 41
    if-eqz v1, :cond_3

    .line 43
    iget-object v2, p0, Landroidx/compose/ui/platform/n4;->l:Landroidx/compose/ui/platform/u1;

    .line 45
    iget-object v3, p0, Landroidx/compose/ui/platform/n4;->j:Landroidx/compose/ui/graphics/a2;

    .line 47
    new-instance v4, Landroidx/compose/ui/platform/n4$d;

    .line 49
    invoke-direct {v4, v1}, Landroidx/compose/ui/platform/n4$d;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 52
    invoke-interface {v2, v3, v0, v4}, Landroidx/compose/ui/platform/u1;->a0(Landroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/d4;Lkotlin/jvm/functions/Function1;)V

    .line 55
    :cond_3
    const/4 v0, 0x0

    .line 56
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/n4;->v(Z)V

    .line 59
    return-void
.end method

.method public s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/n4;->o:Z

    .line 3
    return v0
.end method

.method public final u()Landroidx/compose/ui/platform/AndroidComposeView;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/n4;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    return-object v0
.end method

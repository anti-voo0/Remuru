.class public final Landroidx/compose/foundation/n4;
.super Landroidx/compose/ui/g0$d;
.source "Magnifier.android.kt"

# interfaces
.implements Landroidx/compose/ui/node/v;
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/node/k2;
.implements Landroidx/compose/ui/node/s1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Magnifier.android.kt\nandroidx/compose/foundation/MagnifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,496:1\n85#2:497\n117#2,2:498\n1#3:500\n273#4:501\n273#4:502\n*S KotlinDebug\n*F\n+ 1 Magnifier.android.kt\nandroidx/compose/foundation/MagnifierNode\n*L\n282#1:497\n282#1:498,2\n427#1:501\n434#1:502\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008/\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u009b\u0001\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006\u00a2\u0006\u0002\u0008\t\u0012\u001b\u0008\u0002\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006\u00a2\u0006\u0002\u0008\t\u0012\u0016\u0008\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u000c\u0012\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014\u0012\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0014\u0012\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u0011\u0012\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ\u008f\u0001\u0010 \u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006\u00a2\u0006\u0002\u0008\t2\u0019\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006\u00a2\u0006\u0002\u0008\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000c2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008#\u0010\u001dJ\u000f\u0010$\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008$\u0010\u001dJ\u0013\u0010&\u001a\u00020\r*\u00020%H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u0013\u0010-\u001a\u00020\r*\u00020,H\u0016\u00a2\u0006\u0004\u0008-\u0010.R3\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006\u00a2\u0006\u0002\u0008\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R5\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006\u00a2\u0006\u0002\u0008\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00085\u00100\u001a\u0004\u00086\u00102\"\u0004\u00087\u00104R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00088\u00100\u001a\u0004\u00089\u00102\"\u0004\u0008:\u00104R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>\"\u0004\u0008?\u0010@R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010D\"\u0004\u0008E\u0010FR\"\u0010\u0013\u001a\u00020\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008G\u0010H\u001a\u0004\u0008I\u0010J\"\u0004\u0008K\u0010LR\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008M\u0010<\u001a\u0004\u0008N\u0010>\"\u0004\u0008O\u0010@R\"\u0010\u0016\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008P\u0010<\u001a\u0004\u0008Q\u0010>\"\u0004\u0008R\u0010@R\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010B\u001a\u0004\u0008T\u0010D\"\u0004\u0008U\u0010FR\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008V\u0010W\u001a\u0004\u0008X\u0010Y\"\u0004\u0008Z\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008]\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR/\u0010m\u001a\u0004\u0018\u00010(2\u0008\u0010g\u001a\u0004\u0018\u00010(8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008h\u0010i\u001a\u0004\u0008j\u0010k\"\u0004\u0008l\u0010+R\u001e\u0010q\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008o\u0010pR\u0016\u0010s\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008r\u0010HR\u0018\u0010v\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010uR\u001e\u0010z\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010w8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008x\u0010yR\u0014\u0010|\u001a\u00020\u00088BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008{\u0010J\u00a8\u0006}"
    }
    d2 = {
        "Landroidx/compose/foundation/n4;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/v;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/ui/node/s1;",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/unit/e;",
        "Lo0/g;",
        "Lkotlin/ExtensionFunctionType;",
        "sourceCenter",
        "magnifierCenter",
        "Landroidx/compose/ui/unit/m;",
        "",
        "onSizeChanged",
        "",
        "zoom",
        "",
        "useTextDefault",
        "size",
        "Landroidx/compose/ui/unit/i;",
        "cornerRadius",
        "elevation",
        "clippingEnabled",
        "Landroidx/compose/foundation/m5;",
        "platformMagnifierFactory",
        "<init>",
        "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "zc",
        "()V",
        "Mc",
        "Nc",
        "Lc",
        "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/m5;)V",
        "Pb",
        "Qb",
        "X7",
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
        "p",
        "Lkotlin/jvm/functions/Function1;",
        "vc",
        "()Lkotlin/jvm/functions/Function1;",
        "Ic",
        "(Lkotlin/jvm/functions/Function1;)V",
        "q",
        "rc",
        "Ec",
        "r",
        "sc",
        "Fc",
        "s",
        "F",
        "xc",
        "()F",
        "Kc",
        "(F)V",
        "t",
        "Z",
        "wc",
        "()Z",
        "Jc",
        "(Z)V",
        "u",
        "J",
        "uc",
        "()J",
        "Hc",
        "(J)V",
        "v",
        "pc",
        "Bc",
        "w",
        "qc",
        "Cc",
        "x",
        "oc",
        "Ac",
        "y",
        "Landroidx/compose/foundation/m5;",
        "tc",
        "()Landroidx/compose/foundation/m5;",
        "Gc",
        "(Landroidx/compose/foundation/m5;)V",
        "Landroid/view/View;",
        "z",
        "Landroid/view/View;",
        "view",
        "A",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/foundation/l5;",
        "B",
        "Landroidx/compose/foundation/l5;",
        "magnifier",
        "<set-?>",
        "C",
        "Landroidx/compose/runtime/e5;",
        "O",
        "()Landroidx/compose/ui/layout/j0;",
        "Dc",
        "layoutCoordinates",
        "Landroidx/compose/runtime/d9;",
        "D",
        "Landroidx/compose/runtime/d9;",
        "anchorPositionInRootState",
        "E",
        "sourceCenterInRoot",
        "Landroidx/compose/ui/unit/v;",
        "Landroidx/compose/ui/unit/v;",
        "previousSize",
        "Lkotlinx/coroutines/channels/p;",
        "G",
        "Lkotlinx/coroutines/channels/p;",
        "drawSignalChannel",
        "mc",
        "anchorPositionInRoot",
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
        "SMAP\nMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Magnifier.android.kt\nandroidx/compose/foundation/MagnifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,496:1\n85#2:497\n117#2,2:498\n1#3:500\n273#4:501\n273#4:502\n*S KotlinDebug\n*F\n+ 1 Magnifier.android.kt\nandroidx/compose/foundation/MagnifierNode\n*L\n282#1:497\n282#1:498,2\n427#1:501\n434#1:502\n*E\n"
    }
.end annotation


# static fields
.field public static final H:I = 0x8


# instance fields
.field private A:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private B:Landroidx/compose/foundation/l5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final C:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private D:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private E:J

.field private F:Landroidx/compose/ui/unit/v;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private G:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private p:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private r:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/m;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private s:F

.field private t:Z

.field private u:J

.field private v:F

.field private w:F

.field private x:Z

.field private y:Landroidx/compose/foundation/m5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private z:Landroid/view/View;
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

.method private constructor <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/m;",
            "Lkotlin/Unit;",
            ">;FZJFFZ",
            "Landroidx/compose/foundation/m5;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/n4;->p:Lkotlin/jvm/functions/Function1;

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/n4;->q:Lkotlin/jvm/functions/Function1;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/n4;->r:Lkotlin/jvm/functions/Function1;

    .line 6
    iput p4, p0, Landroidx/compose/foundation/n4;->s:F

    .line 7
    iput-boolean p5, p0, Landroidx/compose/foundation/n4;->t:Z

    .line 8
    iput-wide p6, p0, Landroidx/compose/foundation/n4;->u:J

    .line 9
    iput p8, p0, Landroidx/compose/foundation/n4;->v:F

    .line 10
    iput p9, p0, Landroidx/compose/foundation/n4;->w:F

    .line 11
    iput-boolean p10, p0, Landroidx/compose/foundation/n4;->x:Z

    .line 12
    iput-object p11, p0, Landroidx/compose/foundation/n4;->y:Landroidx/compose/foundation/m5;

    .line 13
    invoke-static {}, Landroidx/compose/runtime/t8;->o()Landroidx/compose/runtime/r8;

    move-result-object p1

    const/4 p2, 0x0

    invoke-static {p2, p1}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/n4;->C:Landroidx/compose/runtime/e5;

    .line 14
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Lo0/g;->b()J

    move-result-wide p1

    .line 16
    iput-wide p1, p0, Landroidx/compose/foundation/n4;->E:J

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p13, p12, 0x2

    const/4 v0, 0x0

    if-eqz p13, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p13, p12, 0x4

    if-eqz p13, :cond_1

    move-object p3, v0

    :cond_1
    and-int/lit8 p13, p12, 0x8

    if-eqz p13, :cond_2

    const/high16 p4, 0x7fc00000    # Float.NaN

    :cond_2
    and-int/lit8 p13, p12, 0x10

    if-eqz p13, :cond_3

    const/4 p5, 0x0

    :cond_3
    and-int/lit8 p13, p12, 0x20

    if-eqz p13, :cond_4

    .line 17
    sget-object p6, Landroidx/compose/ui/unit/m;->b:Landroidx/compose/ui/unit/m$a;

    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/unit/m;->a()J

    move-result-wide p6

    :cond_4
    and-int/lit8 p13, p12, 0x40

    if-eqz p13, :cond_5

    .line 19
    sget-object p8, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    invoke-virtual {p8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    move-result p8

    :cond_5
    and-int/lit16 p13, p12, 0x80

    if-eqz p13, :cond_6

    .line 21
    sget-object p9, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    invoke-virtual {p9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    move-result p9

    :cond_6
    and-int/lit16 p13, p12, 0x100

    if-eqz p13, :cond_7

    const/4 p10, 0x1

    :cond_7
    and-int/lit16 p12, p12, 0x200

    if-eqz p12, :cond_8

    .line 23
    sget-object p11, Landroidx/compose/foundation/m5;->a:Landroidx/compose/foundation/m5$a;

    invoke-virtual {p11}, Landroidx/compose/foundation/m5$a;->a()Landroidx/compose/foundation/m5;

    move-result-object p11

    :cond_8
    move-object p12, p11

    move p11, p10

    move p10, p9

    move p9, p8

    move-wide p7, p6

    move p6, p5

    move p5, p4

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    .line 24
    invoke-direct/range {p1 .. p12}, Landroidx/compose/foundation/n4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;)V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p11}, Landroidx/compose/foundation/n4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;)V

    return-void
.end method

.method private final Dc(Landroidx/compose/ui/layout/j0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n4;->C:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final Mc()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n4;->A:Landroidx/compose/ui/unit/e;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Landroidx/compose/foundation/n4;->A:Landroidx/compose/ui/unit/e;

    .line 15
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/n4;->p:Lkotlin/jvm/functions/Function1;

    .line 17
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lo0/g;

    .line 23
    invoke-virtual {v1}, Lo0/g;->B()J

    .line 26
    move-result-wide v1

    .line 27
    const-wide v3, 0x7fffffff7fffffffL

    .line 32
    and-long v5, v1, v3

    .line 34
    const-wide v7, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 39
    cmp-long v5, v5, v7

    .line 41
    if-eqz v5, :cond_5

    .line 43
    invoke-direct {p0}, Landroidx/compose/foundation/n4;->mc()J

    .line 46
    move-result-wide v5

    .line 47
    and-long/2addr v5, v3

    .line 48
    cmp-long v5, v5, v7

    .line 50
    if-eqz v5, :cond_5

    .line 52
    invoke-direct {p0}, Landroidx/compose/foundation/n4;->mc()J

    .line 55
    move-result-wide v5

    .line 56
    invoke-static {v5, v6, v1, v2}, Lo0/g;->w(JJ)J

    .line 59
    move-result-wide v1

    .line 60
    iput-wide v1, p0, Landroidx/compose/foundation/n4;->E:J

    .line 62
    iget-object v1, p0, Landroidx/compose/foundation/n4;->q:Lkotlin/jvm/functions/Function1;

    .line 64
    if-eqz v1, :cond_2

    .line 66
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Lo0/g;

    .line 72
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 75
    move-result-wide v0

    .line 76
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 83
    move-result-wide v1

    .line 84
    and-long/2addr v1, v3

    .line 85
    cmp-long v1, v1, v7

    .line 87
    if-eqz v1, :cond_1

    .line 89
    goto :goto_0

    .line 90
    :cond_1
    const/4 v0, 0x0

    .line 91
    :goto_0
    if-eqz v0, :cond_2

    .line 93
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 96
    move-result-wide v0

    .line 97
    invoke-direct {p0}, Landroidx/compose/foundation/n4;->mc()J

    .line 100
    move-result-wide v2

    .line 101
    invoke-static {v2, v3, v0, v1}, Lo0/g;->w(JJ)J

    .line 104
    move-result-wide v0

    .line 105
    :goto_1
    move-wide v5, v0

    .line 106
    goto :goto_2

    .line 107
    :cond_2
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 109
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    invoke-static {}, Lo0/g;->b()J

    .line 115
    move-result-wide v0

    .line 116
    goto :goto_1

    .line 117
    :goto_2
    iget-object v0, p0, Landroidx/compose/foundation/n4;->B:Landroidx/compose/foundation/l5;

    .line 119
    if-nez v0, :cond_3

    .line 121
    invoke-direct {p0}, Landroidx/compose/foundation/n4;->zc()V

    .line 124
    :cond_3
    iget-object v2, p0, Landroidx/compose/foundation/n4;->B:Landroidx/compose/foundation/l5;

    .line 126
    if-eqz v2, :cond_4

    .line 128
    iget-wide v3, p0, Landroidx/compose/foundation/n4;->E:J

    .line 130
    iget v7, p0, Landroidx/compose/foundation/n4;->s:F

    .line 132
    invoke-interface/range {v2 .. v7}, Landroidx/compose/foundation/l5;->c(JJF)V

    .line 135
    :cond_4
    invoke-direct {p0}, Landroidx/compose/foundation/n4;->Nc()V

    .line 138
    return-void

    .line 139
    :cond_5
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 141
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    invoke-static {}, Lo0/g;->b()J

    .line 147
    move-result-wide v0

    .line 148
    iput-wide v0, p0, Landroidx/compose/foundation/n4;->E:J

    .line 150
    iget-object v0, p0, Landroidx/compose/foundation/n4;->B:Landroidx/compose/foundation/l5;

    .line 152
    if-eqz v0, :cond_6

    .line 154
    invoke-interface {v0}, Landroidx/compose/foundation/l5;->dismiss()V

    .line 157
    :cond_6
    return-void
.end method

.method private final Nc()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n4;->B:Landroidx/compose/foundation/l5;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/n4;->A:Landroidx/compose/ui/unit/e;

    .line 8
    if-nez v1, :cond_1

    .line 10
    goto :goto_0

    .line 11
    :cond_1
    invoke-interface {v0}, Landroidx/compose/foundation/l5;->b()J

    .line 14
    move-result-wide v2

    .line 15
    iget-object v4, p0, Landroidx/compose/foundation/n4;->F:Landroidx/compose/ui/unit/v;

    .line 17
    invoke-static {v2, v3, v4}, Landroidx/compose/ui/unit/v;->g(JLjava/lang/Object;)Z

    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_3

    .line 23
    iget-object v2, p0, Landroidx/compose/foundation/n4;->r:Lkotlin/jvm/functions/Function1;

    .line 25
    if-eqz v2, :cond_2

    .line 27
    invoke-interface {v0}, Landroidx/compose/foundation/l5;->b()J

    .line 30
    move-result-wide v3

    .line 31
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 34
    move-result-wide v3

    .line 35
    invoke-interface {v1, v3, v4}, Landroidx/compose/ui/unit/e;->O0(J)J

    .line 38
    move-result-wide v3

    .line 39
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/m;->c(J)Landroidx/compose/ui/unit/m;

    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    :cond_2
    invoke-interface {v0}, Landroidx/compose/foundation/l5;->b()J

    .line 49
    move-result-wide v0

    .line 50
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Landroidx/compose/foundation/n4;->F:Landroidx/compose/ui/unit/v;

    .line 56
    :cond_3
    :goto_0
    return-void
.end method

.method private final O()Landroidx/compose/ui/layout/j0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n4;->C:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/layout/j0;

    .line 9
    return-object v0
.end method

.method public static gc(Landroidx/compose/foundation/n4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/n4;->Mc()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static hc(Landroidx/compose/foundation/n4;)Lo0/g;
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/n4;->E:J

    .line 3
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic ic(Landroidx/compose/foundation/n4;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/n4;->nc(Landroidx/compose/foundation/n4;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic jc(Landroidx/compose/foundation/n4;)Lkotlinx/coroutines/channels/p;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/n4;->G:Lkotlinx/coroutines/channels/p;

    .line 3
    return-object p0
.end method

.method public static final synthetic kc(Landroidx/compose/foundation/n4;)Landroidx/compose/foundation/l5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/n4;->B:Landroidx/compose/foundation/l5;

    .line 3
    return-object p0
.end method

.method private static final lc(Landroidx/compose/foundation/n4;)Lo0/g;
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/n4;->E:J

    .line 3
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final mc()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n4;->D:Landroidx/compose/runtime/d9;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/l4;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/foundation/l4;-><init>(Landroidx/compose/foundation/n4;)V

    .line 10
    invoke-static {v0}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/n4;->D:Landroidx/compose/runtime/d9;

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/n4;->D:Landroidx/compose/runtime/d9;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lo0/g;

    .line 26
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 29
    move-result-wide v0

    .line 30
    return-wide v0

    .line 31
    :cond_1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 33
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    invoke-static {}, Lo0/g;->b()J

    .line 39
    move-result-wide v0

    .line 40
    return-wide v0
.end method

.method private static final nc(Landroidx/compose/foundation/n4;)Lo0/g;
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/n4;->O()Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/compose/ui/layout/k0;->h(Landroidx/compose/ui/layout/j0;)J

    .line 10
    move-result-wide v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Lo0/g;->b()J

    .line 20
    move-result-wide v0

    .line 21
    :goto_0
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method private static final yc(Landroidx/compose/foundation/n4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/n4;->Mc()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final zc()V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n4;->B:Landroidx/compose/foundation/l5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/l5;->dismiss()V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/n4;->z:Landroid/view/View;

    .line 10
    if-nez v0, :cond_1

    .line 12
    invoke-static {p0}, Landroidx/compose/ui/node/l;->a(Landroidx/compose/ui/node/j;)Landroid/view/View;

    .line 15
    move-result-object v0

    .line 16
    :cond_1
    move-object v2, v0

    .line 17
    iput-object v2, p0, Landroidx/compose/foundation/n4;->z:Landroid/view/View;

    .line 19
    iget-object v0, p0, Landroidx/compose/foundation/n4;->A:Landroidx/compose/ui/unit/e;

    .line 21
    if-nez v0, :cond_2

    .line 23
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 30
    move-result-object v0

    .line 31
    :cond_2
    move-object v9, v0

    .line 32
    iput-object v9, p0, Landroidx/compose/foundation/n4;->A:Landroidx/compose/ui/unit/e;

    .line 34
    iget-object v1, p0, Landroidx/compose/foundation/n4;->y:Landroidx/compose/foundation/m5;

    .line 36
    iget-boolean v3, p0, Landroidx/compose/foundation/n4;->t:Z

    .line 38
    iget-wide v4, p0, Landroidx/compose/foundation/n4;->u:J

    .line 40
    iget v6, p0, Landroidx/compose/foundation/n4;->v:F

    .line 42
    iget v7, p0, Landroidx/compose/foundation/n4;->w:F

    .line 44
    iget-boolean v8, p0, Landroidx/compose/foundation/n4;->x:Z

    .line 46
    iget v10, p0, Landroidx/compose/foundation/n4;->s:F

    .line 48
    invoke-interface/range {v1 .. v10}, Landroidx/compose/foundation/m5;->a(Landroid/view/View;ZJFFZLandroidx/compose/ui/unit/e;F)Landroidx/compose/foundation/l5;

    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Landroidx/compose/foundation/n4;->B:Landroidx/compose/foundation/l5;

    .line 54
    invoke-direct {p0}, Landroidx/compose/foundation/n4;->Nc()V

    .line 57
    return-void
.end method


# virtual methods
.method public final Ac(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/n4;->x:Z

    .line 3
    return-void
.end method

.method public final Bc(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/n4;->v:F

    .line 3
    return-void
.end method

.method public final Cc(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/n4;->w:F

    .line 3
    return-void
.end method

.method public final Ec(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/n4;->q:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final Fc(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/m;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/n4;->r:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final Gc(Landroidx/compose/foundation/m5;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/m5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/n4;->y:Landroidx/compose/foundation/m5;

    .line 3
    return-void
.end method

.method public final Hc(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/n4;->u:J

    .line 3
    return-void
.end method

.method public final Ic(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/n4;->p:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final Jc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/n4;->t:Z

    .line 3
    return-void
.end method

.method public final Kc(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/n4;->s:F

    .line 3
    return-void
.end method

.method public final Lc(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/m5;)V
    .locals 21
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/foundation/m5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;FZJFFZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/m;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/m5;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p3

    .line 5
    move/from16 v2, p4

    .line 7
    move-wide/from16 v3, p5

    .line 9
    move/from16 v5, p7

    .line 11
    move/from16 v6, p8

    .line 13
    move/from16 v7, p9

    .line 15
    move-object/from16 v8, p11

    .line 17
    iget v9, v0, Landroidx/compose/foundation/n4;->s:F

    .line 19
    iget-wide v10, v0, Landroidx/compose/foundation/n4;->u:J

    .line 21
    iget v12, v0, Landroidx/compose/foundation/n4;->v:F

    .line 23
    iget-boolean v13, v0, Landroidx/compose/foundation/n4;->t:Z

    .line 25
    iget v14, v0, Landroidx/compose/foundation/n4;->w:F

    .line 27
    iget-boolean v15, v0, Landroidx/compose/foundation/n4;->x:Z

    .line 29
    move/from16 v16, v15

    .line 31
    iget-object v15, v0, Landroidx/compose/foundation/n4;->y:Landroidx/compose/foundation/m5;

    .line 33
    move-object/from16 v17, v15

    .line 35
    iget-object v15, v0, Landroidx/compose/foundation/n4;->z:Landroid/view/View;

    .line 37
    move-object/from16 v18, v15

    .line 39
    iget-object v15, v0, Landroidx/compose/foundation/n4;->A:Landroidx/compose/ui/unit/e;

    .line 41
    move-object/from16 v19, v15

    .line 43
    move-object/from16 v15, p1

    .line 45
    iput-object v15, v0, Landroidx/compose/foundation/n4;->p:Lkotlin/jvm/functions/Function1;

    .line 47
    move-object/from16 v15, p2

    .line 49
    iput-object v15, v0, Landroidx/compose/foundation/n4;->q:Lkotlin/jvm/functions/Function1;

    .line 51
    iput v1, v0, Landroidx/compose/foundation/n4;->s:F

    .line 53
    iput-boolean v2, v0, Landroidx/compose/foundation/n4;->t:Z

    .line 55
    iput-wide v3, v0, Landroidx/compose/foundation/n4;->u:J

    .line 57
    iput v5, v0, Landroidx/compose/foundation/n4;->v:F

    .line 59
    iput v6, v0, Landroidx/compose/foundation/n4;->w:F

    .line 61
    iput-boolean v7, v0, Landroidx/compose/foundation/n4;->x:Z

    .line 63
    move-object/from16 v15, p10

    .line 65
    iput-object v15, v0, Landroidx/compose/foundation/n4;->r:Lkotlin/jvm/functions/Function1;

    .line 67
    iput-object v8, v0, Landroidx/compose/foundation/n4;->y:Landroidx/compose/foundation/m5;

    .line 69
    invoke-static {v0}, Landroidx/compose/ui/node/l;->a(Landroidx/compose/ui/node/j;)Landroid/view/View;

    .line 72
    move-result-object v15

    .line 73
    invoke-static {v0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 76
    move-result-object v20

    .line 77
    move-object/from16 p1, v15

    .line 79
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 82
    move-result-object v15

    .line 83
    move-object/from16 p2, v15

    .line 85
    iget-object v15, v0, Landroidx/compose/foundation/n4;->B:Landroidx/compose/foundation/l5;

    .line 87
    if-eqz v15, :cond_2

    .line 89
    invoke-static {v1, v9}, Landroidx/compose/foundation/o4;->a(FF)Z

    .line 92
    move-result v1

    .line 93
    if-nez v1, :cond_0

    .line 95
    invoke-interface {v8}, Landroidx/compose/foundation/m5;->b()Z

    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_1

    .line 101
    :cond_0
    invoke-static {v3, v4, v10, v11}, Landroidx/compose/ui/unit/m;->l(JJ)Z

    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_1

    .line 107
    invoke-static {v5, v12}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 110
    move-result v1

    .line 111
    if-eqz v1, :cond_1

    .line 113
    invoke-static {v6, v14}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 116
    move-result v1

    .line 117
    if-eqz v1, :cond_1

    .line 119
    if-ne v2, v13, :cond_1

    .line 121
    move/from16 v1, v16

    .line 123
    if-ne v7, v1, :cond_1

    .line 125
    move-object/from16 v1, v17

    .line 127
    invoke-static {v8, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    move-result v1

    .line 131
    if-eqz v1, :cond_1

    .line 133
    move-object/from16 v2, p1

    .line 135
    move-object/from16 v1, v18

    .line 137
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_1

    .line 143
    move-object/from16 v2, p2

    .line 145
    move-object/from16 v1, v19

    .line 147
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    move-result v1

    .line 151
    if-nez v1, :cond_2

    .line 153
    :cond_1
    invoke-direct {v0}, Landroidx/compose/foundation/n4;->zc()V

    .line 156
    :cond_2
    invoke-direct {v0}, Landroidx/compose/foundation/n4;->Mc()V

    .line 159
    return-void
.end method

.method public Pb()V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/n4;->X7()V

    .line 4
    const/4 v0, 0x7

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v1, v2, v2, v0, v2}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/n4;->G:Lkotlinx/coroutines/channels/p;

    .line 13
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 16
    move-result-object v3

    .line 17
    sget-object v5, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 19
    new-instance v6, Landroidx/compose/foundation/n4$a;

    .line 21
    invoke-direct {v6, p0, v2}, Landroidx/compose/foundation/n4$a;-><init>(Landroidx/compose/foundation/n4;Lkotlin/coroutines/Continuation;)V

    .line 24
    const/4 v7, 0x1

    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 30
    return-void
.end method

.method public Qb()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n4;->B:Landroidx/compose/foundation/l5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/l5;->dismiss()V

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Landroidx/compose/foundation/n4;->B:Landroidx/compose/foundation/l5;

    .line 11
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    iget-object p1, p0, Landroidx/compose/foundation/n4;->G:Lkotlinx/coroutines/channels/p;

    .line 6
    if-eqz p1, :cond_0

    .line 8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    invoke-interface {p1, v0}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    :cond_0
    return-void
.end method

.method public X7()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/j4;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/j4;-><init>(Landroidx/compose/foundation/n4;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 9
    return-void
.end method

.method public final oc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/n4;->x:Z

    .line 3
    return v0
.end method

.method public final pc()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/n4;->v:F

    .line 3
    return v0
.end method

.method public final qc()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/n4;->w:F

    .line 3
    return v0
.end method

.method public final rc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n4;->q:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final sc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/unit/m;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n4;->r:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public t0(Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/n4;->Dc(Landroidx/compose/ui/layout/j0;)V

    .line 4
    return-void
.end method

.method public final tc()Landroidx/compose/foundation/m5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n4;->y:Landroidx/compose/foundation/m5;

    .line 3
    return-object v0
.end method

.method public final uc()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/n4;->u:J

    .line 3
    return-wide v0
.end method

.method public final vc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/n4;->p:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/o4;->b()Landroidx/compose/ui/semantics/j0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/compose/foundation/k4;

    .line 7
    invoke-direct {v1, p0}, Landroidx/compose/foundation/k4;-><init>(Landroidx/compose/foundation/n4;)V

    .line 10
    invoke-interface {p1, v0, v1}, Landroidx/compose/ui/semantics/k0;->b(Landroidx/compose/ui/semantics/j0;Ljava/lang/Object;)V

    .line 13
    return-void
.end method

.method public final wc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/n4;->t:Z

    .line 3
    return v0
.end method

.method public final xc()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/n4;->s:F

    .line 3
    return v0
.end method

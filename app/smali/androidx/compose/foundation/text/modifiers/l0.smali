.class public final Landroidx/compose/foundation/text/modifiers/l0;
.super Landroidx/compose/ui/g0$d;
.source "TextStringSimpleNode.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/node/k2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/modifiers/l0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextStringSimpleNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextStringSimpleNode.kt\nandroidx/compose/foundation/text/modifiers/TextStringSimpleNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 8 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 9 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,516:1\n1#2:517\n27#3,3:518\n31#3:535\n27#4:521\n27#4:522\n54#5:523\n54#5:525\n59#5:527\n59#5:529\n54#5:531\n59#5:533\n54#5:542\n59#5:544\n85#6:524\n85#6:526\n90#6:528\n90#6:530\n85#6:532\n90#6:534\n85#6:543\n90#6:545\n109#7,5:536\n233#8:541\n635#9:546\n635#9:547\n*S KotlinDebug\n*F\n+ 1 TextStringSimpleNode.kt\nandroidx/compose/foundation/text/modifiers/TextStringSimpleNode\n*L\n389#1:518,3\n389#1:535\n406#1:521\n407#1:522\n414#1:523\n415#1:525\n416#1:527\n417#1:529\n421#1:531\n421#1:533\n465#1:542\n466#1:544\n414#1:524\n415#1:526\n416#1:528\n417#1:530\n421#1:532\n421#1:534\n465#1:543\n466#1:545\n458#1:536,5\n462#1:541\n493#1:546\n495#1:547\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001pBS\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u0012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000f\u0012\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u000f\u0010&\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008&\u0010%J\u001f\u0010(\u001a\u00020\r2\u0008\u0010\'\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008(\u0010)J\u0015\u0010*\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008*\u0010\"J=\u0010+\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008+\u0010,J%\u00100\u001a\u00020#2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\r\u00a2\u0006\u0004\u00080\u00101J\u0013\u00103\u001a\u00020#*\u000202H\u0016\u00a2\u0006\u0004\u00083\u00104J#\u0010;\u001a\u00020:*\u0002052\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0016\u00a2\u0006\u0004\u0008;\u0010<J#\u0010?\u001a\u00020\u000f*\u00020\u00162\u0006\u00107\u001a\u00020=2\u0006\u0010>\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008?\u0010@J#\u0010B\u001a\u00020\u000f*\u00020\u00162\u0006\u00107\u001a\u00020=2\u0006\u0010A\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008B\u0010@J#\u0010C\u001a\u00020\u000f*\u00020\u00162\u0006\u00107\u001a\u00020=2\u0006\u0010>\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008C\u0010@J#\u0010D\u001a\u00020\u000f*\u00020\u00162\u0006\u00107\u001a\u00020=2\u0006\u0010A\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008D\u0010@J\u0013\u0010F\u001a\u00020#*\u00020EH\u0016\u00a2\u0006\u0004\u0008F\u0010GR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0016\u0010\u0008\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0016\u0010\u000c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010OR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010OR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR*\u0010[\u001a\u0010\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\u000f\u0018\u00010V8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008X\u0010Y\u0012\u0004\u0008Z\u0010%R\u0018\u0010^\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\\\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008_\u0010KR*\u0010f\u001a\u0016\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020c0b\u0012\u0004\u0012\u00020\r\u0018\u00010a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008h\u0010iR\u0014\u0010l\u001a\u00020\u00178BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010\u001fR\u0014\u0010o\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008m\u0010n\u00a8\u0006q"
    }
    d2 = {
        "Landroidx/compose/foundation/text/modifiers/l0;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/node/k2;",
        "",
        "text",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "Landroidx/compose/ui/text/style/z;",
        "overflow",
        "",
        "softWrap",
        "",
        "maxLines",
        "minLines",
        "Landroidx/compose/ui/graphics/o2;",
        "overrideColor",
        "<init>",
        "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILandroidx/compose/ui/graphics/o2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/layout/b0;",
        "Landroidx/compose/foundation/text/modifiers/j;",
        "tc",
        "(Landroidx/compose/ui/layout/b0;)Landroidx/compose/foundation/text/modifiers/j;",
        "Landroidx/compose/foundation/text/modifiers/u;",
        "phase",
        "xc",
        "(I)Z",
        "uc",
        "()Landroidx/compose/foundation/text/modifiers/j;",
        "updatedText",
        "yc",
        "(Ljava/lang/String;)Z",
        "",
        "pc",
        "()V",
        "vc",
        "color",
        "zc",
        "(Landroidx/compose/ui/graphics/o2;Landroidx/compose/ui/text/v4;)Z",
        "Bc",
        "Ac",
        "(Landroidx/compose/ui/text/v4;IIZLandroidx/compose/ui/text/font/y$b;I)Z",
        "drawChanged",
        "textChanged",
        "layoutChanged",
        "qc",
        "(ZZZ)V",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/layout/a0;",
        "height",
        "Y",
        "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I",
        "width",
        "q0",
        "b0",
        "j0",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "p",
        "Ljava/lang/String;",
        "q",
        "Landroidx/compose/ui/text/v4;",
        "r",
        "Landroidx/compose/ui/text/font/y$b;",
        "s",
        "I",
        "t",
        "Z",
        "u",
        "v",
        "w",
        "Landroidx/compose/ui/graphics/o2;",
        "",
        "Landroidx/compose/ui/layout/a;",
        "x",
        "Ljava/util/Map;",
        "rc",
        "baselineCache",
        "y",
        "Landroidx/compose/foundation/text/modifiers/j;",
        "_layoutCache",
        "z",
        "resolvedInheritedStyle",
        "Lkotlin/Function1;",
        "",
        "Landroidx/compose/ui/text/m4;",
        "A",
        "Lkotlin/jvm/functions/Function1;",
        "semanticsTextLayoutResult",
        "Landroidx/compose/foundation/text/modifiers/l0$a;",
        "B",
        "Landroidx/compose/foundation/text/modifiers/l0$a;",
        "textSubstitution",
        "sc",
        "layoutCache",
        "Ib",
        "()Z",
        "shouldAutoInvalidate",
        "a",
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
        "SMAP\nTextStringSimpleNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextStringSimpleNode.kt\nandroidx/compose/foundation/text/modifiers/TextStringSimpleNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 8 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 9 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,516:1\n1#2:517\n27#3,3:518\n31#3:535\n27#4:521\n27#4:522\n54#5:523\n54#5:525\n59#5:527\n59#5:529\n54#5:531\n59#5:533\n54#5:542\n59#5:544\n85#6:524\n85#6:526\n90#6:528\n90#6:530\n85#6:532\n90#6:534\n85#6:543\n90#6:545\n109#7,5:536\n233#8:541\n635#9:546\n635#9:547\n*S KotlinDebug\n*F\n+ 1 TextStringSimpleNode.kt\nandroidx/compose/foundation/text/modifiers/TextStringSimpleNode\n*L\n389#1:518,3\n389#1:535\n406#1:521\n407#1:522\n414#1:523\n415#1:525\n416#1:527\n417#1:529\n421#1:531\n421#1:533\n465#1:542\n466#1:544\n414#1:524\n415#1:526\n416#1:528\n417#1:530\n421#1:532\n421#1:534\n465#1:543\n466#1:545\n458#1:536,5\n462#1:541\n493#1:546\n495#1:547\n*E\n"
    }
.end annotation


# static fields
.field public static final C:I = 0x8


# instance fields
.field private A:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/m4;",
            ">;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private B:Landroidx/compose/foundation/text/modifiers/l0$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private p:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Landroidx/compose/ui/text/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private r:Landroidx/compose/ui/text/font/y$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:I

.field private t:Z

.field private u:I

.field private v:I

.field private w:Landroidx/compose/ui/graphics/o2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private x:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private y:Landroidx/compose/foundation/text/modifiers/j;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private z:Landroidx/compose/ui/text/v4;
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

.method private constructor <init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILandroidx/compose/ui/graphics/o2;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/l0;->p:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/modifiers/l0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 6
    iput p4, p0, Landroidx/compose/foundation/text/modifiers/l0;->s:I

    .line 7
    iput-boolean p5, p0, Landroidx/compose/foundation/text/modifiers/l0;->t:Z

    .line 8
    iput p6, p0, Landroidx/compose/foundation/text/modifiers/l0;->u:I

    .line 9
    iput p7, p0, Landroidx/compose/foundation/text/modifiers/l0;->v:I

    .line 10
    iput-object p8, p0, Landroidx/compose/foundation/text/modifiers/l0;->w:Landroidx/compose/ui/graphics/o2;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILandroidx/compose/ui/graphics/o2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 9

    .prologue
    move/from16 v0, p9

    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_0

    .line 11
    sget-object p4, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    move-result p4

    :cond_0
    move v4, p4

    and-int/lit8 p4, v0, 0x10

    const/4 v1, 0x1

    if-eqz p4, :cond_1

    move v5, v1

    goto :goto_0

    :cond_1
    move v5, p5

    :goto_0
    and-int/lit8 p4, v0, 0x20

    if-eqz p4, :cond_2

    const p4, 0x7fffffff

    move v6, p4

    goto :goto_1

    :cond_2
    move v6, p6

    :goto_1
    and-int/lit8 p4, v0, 0x40

    if-eqz p4, :cond_3

    move v7, v1

    goto :goto_2

    :cond_3
    move/from16 v7, p7

    :goto_2
    and-int/lit16 p4, v0, 0x80

    if-eqz p4, :cond_4

    const/4 p4, 0x0

    move-object v8, p4

    :goto_3
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    goto :goto_4

    :cond_4
    move-object/from16 v8, p8

    goto :goto_3

    .line 13
    :goto_4
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/text/modifiers/l0;-><init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILandroidx/compose/ui/graphics/o2;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILandroidx/compose/ui/graphics/o2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p8}, Landroidx/compose/foundation/text/modifiers/l0;-><init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILandroidx/compose/ui/graphics/o2;)V

    return-void
.end method

.method public static synthetic gc(Landroidx/compose/foundation/text/modifiers/l0;Z)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/modifiers/l0;->nc(Landroidx/compose/foundation/text/modifiers/l0;Z)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic hc(Landroidx/compose/foundation/text/modifiers/l0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/modifiers/l0;->oc(Landroidx/compose/foundation/text/modifiers/l0;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic ic(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/modifiers/l0;->wc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic jc(Landroidx/compose/foundation/text/modifiers/l0;Landroidx/compose/ui/text/f;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/modifiers/l0;->mc(Landroidx/compose/foundation/text/modifiers/l0;Landroidx/compose/ui/text/f;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic kc(Landroidx/compose/foundation/text/modifiers/l0;Ljava/util/List;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/modifiers/l0;->lc(Landroidx/compose/foundation/text/modifiers/l0;Ljava/util/List;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final lc(Landroidx/compose/foundation/text/modifiers/l0;Ljava/util/List;)Z
    .locals 34

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-direct {v0}, Landroidx/compose/foundation/text/modifiers/l0;->sc()Landroidx/compose/foundation/text/modifiers/j;

    .line 6
    move-result-object v1

    .line 7
    iget-object v2, v0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 9
    iget-object v0, v0, Landroidx/compose/foundation/text/modifiers/l0;->w:Landroidx/compose/ui/graphics/o2;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-interface {v0}, Landroidx/compose/ui/graphics/o2;->a()J

    .line 16
    move-result-wide v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 26
    move-result-wide v3

    .line 27
    :goto_0
    const v32, 0xfffffe

    .line 30
    const/16 v33, 0x0

    .line 32
    const-wide/16 v5, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    const/4 v8, 0x0

    .line 36
    const/4 v9, 0x0

    .line 37
    const/4 v10, 0x0

    .line 38
    const/4 v11, 0x0

    .line 39
    const-wide/16 v12, 0x0

    .line 41
    const/4 v14, 0x0

    .line 42
    const/4 v15, 0x0

    .line 43
    const/16 v16, 0x0

    .line 45
    const-wide/16 v17, 0x0

    .line 47
    const/16 v19, 0x0

    .line 49
    const/16 v20, 0x0

    .line 51
    const/16 v21, 0x0

    .line 53
    const/16 v22, 0x0

    .line 55
    const/16 v23, 0x0

    .line 57
    const-wide/16 v24, 0x0

    .line 59
    const/16 v26, 0x0

    .line 61
    const/16 v27, 0x0

    .line 63
    const/16 v28, 0x0

    .line 65
    const/16 v29, 0x0

    .line 67
    const/16 v30, 0x0

    .line 69
    const/16 v31, 0x0

    .line 71
    invoke-static/range {v2 .. v33}, Landroidx/compose/ui/text/v4;->j0(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v1, v0}, Landroidx/compose/foundation/text/modifiers/j;->v(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/m4;

    .line 78
    move-result-object v0

    .line 79
    if-eqz v0, :cond_1

    .line 81
    move-object/from16 v1, p1

    .line 83
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    goto :goto_1

    .line 87
    :cond_1
    const/4 v0, 0x0

    .line 88
    :goto_1
    if-eqz v0, :cond_2

    .line 90
    const/4 v0, 0x1

    .line 91
    return v0

    .line 92
    :cond_2
    const/4 v0, 0x0

    .line 93
    return v0
.end method

.method private static final mc(Landroidx/compose/foundation/text/modifiers/l0;Landroidx/compose/ui/text/f;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/l0;->yc(Ljava/lang/String;)Z

    .line 8
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/l0;->vc()V

    .line 11
    const/4 p0, 0x1

    .line 12
    return p0
.end method

.method private static final nc(Landroidx/compose/foundation/text/modifiers/l0;Z)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->B:Landroidx/compose/foundation/text/modifiers/l0$a;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    if-eqz v0, :cond_1

    .line 9
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/modifiers/l0$a;->l(Z)V

    .line 12
    :cond_1
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/l0;->vc()V

    .line 15
    const/4 p0, 0x1

    .line 16
    return p0
.end method

.method private static final oc(Landroidx/compose/foundation/text/modifiers/l0;)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->B:Landroidx/compose/foundation/text/modifiers/l0$a;

    .line 4
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/l0;->vc()V

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0
.end method

.method private final pc()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->B:Landroidx/compose/foundation/text/modifiers/l0$a;

    .line 4
    return-void
.end method

.method private static synthetic rc()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final sc()Landroidx/compose/foundation/text/modifiers/j;
    .locals 10

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/foundation/k2;->d:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->z:Landroidx/compose/ui/text/v4;

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 11
    :cond_0
    :goto_0
    move-object v3, v0

    .line 12
    goto :goto_1

    .line 13
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 15
    goto :goto_0

    .line 16
    :goto_1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->y:Landroidx/compose/foundation/text/modifiers/j;

    .line 18
    if-nez v0, :cond_2

    .line 20
    new-instance v1, Landroidx/compose/foundation/text/modifiers/j;

    .line 22
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/l0;->p:Ljava/lang/String;

    .line 24
    iget-object v4, p0, Landroidx/compose/foundation/text/modifiers/l0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 26
    iget v5, p0, Landroidx/compose/foundation/text/modifiers/l0;->s:I

    .line 28
    iget-boolean v6, p0, Landroidx/compose/foundation/text/modifiers/l0;->t:Z

    .line 30
    iget v7, p0, Landroidx/compose/foundation/text/modifiers/l0;->u:I

    .line 32
    iget v8, p0, Landroidx/compose/foundation/text/modifiers/l0;->v:I

    .line 34
    const/4 v9, 0x0

    .line 35
    invoke-direct/range {v1 .. v9}, Landroidx/compose/foundation/text/modifiers/j;-><init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 38
    iput-object v1, p0, Landroidx/compose/foundation/text/modifiers/l0;->y:Landroidx/compose/foundation/text/modifiers/j;

    .line 40
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->y:Landroidx/compose/foundation/text/modifiers/j;

    .line 42
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 45
    return-object v0
.end method

.method private final tc(Landroidx/compose/ui/layout/b0;)Landroidx/compose/foundation/text/modifiers/j;
    .locals 9

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/foundation/k2;->d:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    sget-object v0, Landroidx/compose/foundation/text/modifiers/u;->b:Landroidx/compose/foundation/text/modifiers/u$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/foundation/text/modifiers/u;->c()I

    .line 13
    move-result v0

    .line 14
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/modifiers/l0;->xc(I)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->z:Landroidx/compose/ui/text/v4;

    .line 22
    if-nez v0, :cond_0

    .line 24
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 26
    :cond_0
    move-object v3, v0

    .line 27
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/l0;->sc()Landroidx/compose/foundation/text/modifiers/j;

    .line 30
    move-result-object v1

    .line 31
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/l0;->p:Ljava/lang/String;

    .line 33
    iget-object v4, p0, Landroidx/compose/foundation/text/modifiers/l0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 35
    iget v5, p0, Landroidx/compose/foundation/text/modifiers/l0;->s:I

    .line 37
    iget-boolean v6, p0, Landroidx/compose/foundation/text/modifiers/l0;->t:Z

    .line 39
    iget v7, p0, Landroidx/compose/foundation/text/modifiers/l0;->u:I

    .line 41
    iget v8, p0, Landroidx/compose/foundation/text/modifiers/l0;->v:I

    .line 43
    invoke-virtual/range {v1 .. v8}, Landroidx/compose/foundation/text/modifiers/j;->w(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZII)V

    .line 46
    :cond_1
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/l0;->uc()Landroidx/compose/foundation/text/modifiers/j;

    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/modifiers/j;->p(Landroidx/compose/ui/unit/e;)V

    .line 53
    return-object v0
.end method

.method private final uc()Landroidx/compose/foundation/text/modifiers/j;
    .locals 2
    .annotation build Lkotlin/jvm/JvmName;
        name = "getLayoutCacheOrSubstitute"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->B:Landroidx/compose/foundation/text/modifiers/l0$a;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/l0$a;->j()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_2

    .line 15
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/l0$a;->g()Landroidx/compose/foundation/text/modifiers/j;

    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    return-object v0

    .line 23
    :cond_2
    :goto_1
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/l0;->sc()Landroidx/compose/foundation/text/modifiers/j;

    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method private final vc()V
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->i1()V

    .line 8
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->f1()V

    .line 15
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 18
    return-void
.end method

.method private static final wc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v1, p0

    .line 7
    move-object v0, p1

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method private final xc(I)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->z:Landroidx/compose/ui/text/v4;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 5
    invoke-static {p0, p1, v1}, Landroidx/compose/foundation/text/modifiers/o0;->b(Landroidx/compose/ui/node/j;ILandroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;

    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/l0;->z:Landroidx/compose/ui/text/v4;

    .line 11
    if-nez v0, :cond_0

    .line 13
    const/4 p1, 0x0

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/v4;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result p1

    .line 19
    xor-int/lit8 p1, p1, 0x1

    .line 21
    return p1
.end method

.method private final yc(Ljava/lang/String;)Z
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->B:Landroidx/compose/foundation/text/modifiers/l0$a;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/l0$a;->i()Ljava/lang/String;

    .line 8
    move-result-object v2

    .line 9
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_0

    .line 16
    return v3

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/modifiers/l0$a;->m(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/l0$a;->g()Landroidx/compose/foundation/text/modifiers/j;

    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 28
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/l0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 30
    iget v4, p0, Landroidx/compose/foundation/text/modifiers/l0;->s:I

    .line 32
    iget-boolean v5, p0, Landroidx/compose/foundation/text/modifiers/l0;->t:Z

    .line 34
    iget v6, p0, Landroidx/compose/foundation/text/modifiers/l0;->u:I

    .line 36
    iget v7, p0, Landroidx/compose/foundation/text/modifiers/l0;->v:I

    .line 38
    move-object v1, p1

    .line 39
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/foundation/text/modifiers/j;->w(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZII)V

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return v3

    .line 44
    :cond_2
    new-instance v0, Landroidx/compose/foundation/text/modifiers/l0$a;

    .line 46
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/l0;->p:Ljava/lang/String;

    .line 48
    const/16 v5, 0xc

    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v3, 0x0

    .line 52
    const/4 v4, 0x0

    .line 53
    move-object v2, p1

    .line 54
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/modifiers/l0$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/foundation/text/modifiers/j;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 57
    move-object v9, v0

    .line 58
    new-instance v0, Landroidx/compose/foundation/text/modifiers/j;

    .line 60
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 62
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/l0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 64
    iget v4, p0, Landroidx/compose/foundation/text/modifiers/l0;->s:I

    .line 66
    iget-boolean v5, p0, Landroidx/compose/foundation/text/modifiers/l0;->t:Z

    .line 68
    iget v6, p0, Landroidx/compose/foundation/text/modifiers/l0;->u:I

    .line 70
    iget v7, p0, Landroidx/compose/foundation/text/modifiers/l0;->v:I

    .line 72
    const/4 v8, 0x0

    .line 73
    move-object v1, p1

    .line 74
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/text/modifiers/j;-><init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 77
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/l0;->sc()Landroidx/compose/foundation/text/modifiers/j;

    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1}, Landroidx/compose/foundation/text/modifiers/j;->a()Landroidx/compose/ui/unit/e;

    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/modifiers/j;->p(Landroidx/compose/ui/unit/e;)V

    .line 88
    invoke-virtual {v9, v0}, Landroidx/compose/foundation/text/modifiers/l0$a;->k(Landroidx/compose/foundation/text/modifiers/j;)V

    .line 91
    iput-object v9, p0, Landroidx/compose/foundation/text/modifiers/l0;->B:Landroidx/compose/foundation/text/modifiers/l0$a;

    .line 93
    :goto_0
    const/4 v0, 0x1

    .line 94
    return v0
.end method


# virtual methods
.method public final Ac(Landroidx/compose/ui/text/v4;IIZLandroidx/compose/ui/text/font/y$b;I)Z
    .locals 2
    .param p1    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/v4;->a0(Landroidx/compose/ui/text/v4;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    xor-int/2addr v0, v1

    .line 9
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 11
    iget p1, p0, Landroidx/compose/foundation/text/modifiers/l0;->v:I

    .line 13
    if-eq p1, p2, :cond_0

    .line 15
    iput p2, p0, Landroidx/compose/foundation/text/modifiers/l0;->v:I

    .line 17
    move v0, v1

    .line 18
    :cond_0
    iget p1, p0, Landroidx/compose/foundation/text/modifiers/l0;->u:I

    .line 20
    if-eq p1, p3, :cond_1

    .line 22
    iput p3, p0, Landroidx/compose/foundation/text/modifiers/l0;->u:I

    .line 24
    move v0, v1

    .line 25
    :cond_1
    iget-boolean p1, p0, Landroidx/compose/foundation/text/modifiers/l0;->t:Z

    .line 27
    if-eq p1, p4, :cond_2

    .line 29
    iput-boolean p4, p0, Landroidx/compose/foundation/text/modifiers/l0;->t:Z

    .line 31
    move v0, v1

    .line 32
    :cond_2
    iget-object p1, p0, Landroidx/compose/foundation/text/modifiers/l0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 34
    invoke-static {p1, p5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_3

    .line 40
    iput-object p5, p0, Landroidx/compose/foundation/text/modifiers/l0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 42
    move v0, v1

    .line 43
    :cond_3
    iget p1, p0, Landroidx/compose/foundation/text/modifiers/l0;->s:I

    .line 45
    if-ne p1, p6, :cond_4

    .line 47
    return v0

    .line 48
    :cond_4
    iput p6, p0, Landroidx/compose/foundation/text/modifiers/l0;->s:I

    .line 50
    return v1
.end method

.method public final Bc(Ljava/lang/String;)Z
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->p:Ljava/lang/String;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/l0;->p:Ljava/lang/String;

    .line 13
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/l0;->B:Landroidx/compose/foundation/text/modifiers/l0$a;

    .line 16
    const/4 p1, 0x1

    .line 17
    return p1
.end method

.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 11
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto/16 :goto_4

    .line 9
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/l0;->uc()Landroidx/compose/foundation/text/modifiers/j;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/j;->g()Landroidx/compose/ui/text/o0;

    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_d

    .line 19
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/j;->b()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/j;->e()J

    .line 36
    move-result-wide v3

    .line 37
    const/16 v5, 0x20

    .line 39
    shr-long/2addr v3, v5

    .line 40
    long-to-int v3, v3

    .line 41
    int-to-float v5, v3

    .line 42
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/j;->e()J

    .line 45
    move-result-wide v3

    .line 46
    const-wide v6, 0xffffffffL

    .line 51
    and-long/2addr v3, v6

    .line 52
    long-to-int v0, v3

    .line 53
    int-to-float v6, v0

    .line 54
    invoke-interface {v2}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 57
    const/4 v4, 0x0

    .line 58
    const/4 v7, 0x0

    .line 59
    const/4 v3, 0x0

    .line 60
    const/16 v8, 0x10

    .line 62
    const/4 v9, 0x0

    .line 63
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/graphics/z1;->C(Landroidx/compose/ui/graphics/z1;FFFFIILjava/lang/Object;)V

    .line 66
    :cond_1
    :try_start_0
    sget-boolean v0, Landroidx/compose/foundation/k2;->d:Z

    .line 68
    if-eqz v0, :cond_2

    .line 70
    sget-object v0, Landroidx/compose/foundation/text/modifiers/u;->b:Landroidx/compose/foundation/text/modifiers/u$a;

    .line 72
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    invoke-static {}, Landroidx/compose/foundation/text/modifiers/u;->b()I

    .line 78
    move-result v0

    .line 79
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/modifiers/l0;->xc(I)Z

    .line 82
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->z:Landroidx/compose/ui/text/v4;

    .line 84
    if-nez v0, :cond_3

    .line 86
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 88
    goto :goto_0

    .line 89
    :catchall_0
    move-exception v0

    .line 90
    goto/16 :goto_5

    .line 92
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 94
    :cond_3
    :goto_0
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->S()Landroidx/compose/ui/text/style/n;

    .line 97
    move-result-object v3

    .line 98
    if-nez v3, :cond_4

    .line 100
    sget-object v3, Landroidx/compose/ui/text/style/n;->b:Landroidx/compose/ui/text/style/n$a;

    .line 102
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    invoke-static {}, Landroidx/compose/ui/text/style/n;->b()Landroidx/compose/ui/text/style/n;

    .line 108
    move-result-object v3

    .line 109
    :cond_4
    move-object v6, v3

    .line 110
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->N()Landroidx/compose/ui/graphics/h5;

    .line 113
    move-result-object v3

    .line 114
    if-nez v3, :cond_5

    .line 116
    sget-object v3, Landroidx/compose/ui/graphics/h5;->d:Landroidx/compose/ui/graphics/h5$a;

    .line 118
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    invoke-static {}, Landroidx/compose/ui/graphics/h5;->a()Landroidx/compose/ui/graphics/h5;

    .line 124
    move-result-object v3

    .line 125
    :cond_5
    move-object v5, v3

    .line 126
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->u()Landroidx/compose/ui/graphics/drawscope/i;

    .line 129
    move-result-object v3

    .line 130
    if-nez v3, :cond_6

    .line 132
    sget-object v3, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 134
    :cond_6
    move-object v7, v3

    .line 135
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->s()Landroidx/compose/ui/graphics/x1;

    .line 138
    move-result-object v3

    .line 139
    if-eqz v3, :cond_7

    .line 141
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->p()F

    .line 144
    move-result v4

    .line 145
    const/4 v10, 0x0

    .line 146
    const/4 v8, 0x0

    .line 147
    const/16 v9, 0x40

    .line 149
    invoke-static/range {v1 .. v10}, Landroidx/compose/ui/text/o0;->s(Landroidx/compose/ui/text/o0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V

    .line 152
    goto :goto_3

    .line 153
    :cond_7
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/l0;->w:Landroidx/compose/ui/graphics/o2;

    .line 155
    if-eqz v3, :cond_8

    .line 157
    invoke-interface {v3}, Landroidx/compose/ui/graphics/o2;->a()J

    .line 160
    move-result-wide v3

    .line 161
    goto :goto_1

    .line 162
    :cond_8
    sget-object v3, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 164
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 170
    move-result-wide v3

    .line 171
    :goto_1
    const-wide/16 v8, 0x10

    .line 173
    cmp-long v10, v3, v8

    .line 175
    if-eqz v10, :cond_9

    .line 177
    goto :goto_2

    .line 178
    :cond_9
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->t()J

    .line 181
    move-result-wide v3

    .line 182
    cmp-long v3, v3, v8

    .line 184
    if-eqz v3, :cond_a

    .line 186
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->t()J

    .line 189
    move-result-wide v3

    .line 190
    goto :goto_2

    .line 191
    :cond_a
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 193
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 199
    move-result-wide v3

    .line 200
    :goto_2
    const/4 v10, 0x0

    .line 201
    const/4 v8, 0x0

    .line 202
    const/16 v9, 0x20

    .line 204
    invoke-static/range {v1 .. v10}, Landroidx/compose/ui/text/o0;->C(Landroidx/compose/ui/text/o0;Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 207
    :goto_3
    if-eqz p1, :cond_b

    .line 209
    invoke-interface {v2}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 212
    :cond_b
    :goto_4
    return-void

    .line 213
    :goto_5
    if-eqz p1, :cond_c

    .line 215
    invoke-interface {v2}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 218
    :cond_c
    throw v0

    .line 219
    :cond_d
    new-instance p1, Ljava/lang/StringBuilder;

    .line 221
    const-string v0, "Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache="

    .line 223
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 226
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->y:Landroidx/compose/foundation/text/modifiers/j;

    .line 228
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 231
    const-string v0, ", textSubstitution="

    .line 233
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->B:Landroidx/compose/foundation/text/modifiers/l0$a;

    .line 238
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 241
    const/16 v0, 0x29

    .line 243
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 246
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 249
    move-result-object p1

    .line 250
    invoke-static {p1}, Landroidx/compose/foundation/internal/g;->h(Ljava/lang/String;)Ljava/lang/Void;

    .line 253
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 255
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 258
    throw p1
.end method

.method public Y(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/l0;->tc(Landroidx/compose/ui/layout/b0;)Landroidx/compose/foundation/text/modifiers/j;

    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/text/modifiers/j;->m(Landroidx/compose/ui/unit/x;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public b0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/l0;->tc(Landroidx/compose/ui/layout/b0;)Landroidx/compose/foundation/text/modifiers/j;

    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/text/modifiers/j;->l(Landroidx/compose/ui/unit/x;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 4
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
    const-string v0, "TextStringSimpleNode::measure"

    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    :try_start_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/l0;->tc(Landroidx/compose/ui/layout/b0;)Landroidx/compose/foundation/text/modifiers/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, p3, p4, v1}, Landroidx/compose/foundation/text/modifiers/j;->j(JLandroidx/compose/ui/unit/x;)Z

    .line 17
    move-result p3

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/j;->f()Lkotlin/Unit;

    .line 21
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/j;->g()Landroidx/compose/ui/text/o0;

    .line 24
    move-result-object p4

    .line 25
    invoke-static {p4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 28
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/j;->e()J

    .line 31
    move-result-wide v0

    .line 32
    if-eqz p3, :cond_1

    .line 34
    const/4 p3, 0x2

    .line 35
    invoke-static {p0, p3}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Landroidx/compose/ui/node/m1;->f7()V

    .line 42
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/l0;->x:Ljava/util/Map;

    .line 44
    if-nez v2, :cond_0

    .line 46
    new-instance v2, Ljava/util/HashMap;

    .line 48
    invoke-direct {v2, p3}, Ljava/util/HashMap;-><init>(I)V

    .line 51
    iput-object v2, p0, Landroidx/compose/foundation/text/modifiers/l0;->x:Ljava/util/Map;

    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    :goto_0
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 59
    move-result-object p3

    .line 60
    invoke-interface {p4}, Landroidx/compose/ui/text/o0;->j()F

    .line 63
    move-result v3

    .line 64
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 67
    move-result v3

    .line 68
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    move-result-object v3

    .line 72
    invoke-interface {v2, p3, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 78
    move-result-object p3

    .line 79
    invoke-interface {p4}, Landroidx/compose/ui/text/o0;->E()F

    .line 82
    move-result p4

    .line 83
    invoke-static {p4}, Ljava/lang/Math;->round(F)I

    .line 86
    move-result p4

    .line 87
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    move-result-object p4

    .line 91
    invoke-interface {v2, p3, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    :cond_1
    sget-object p3, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 96
    const/16 p4, 0x20

    .line 98
    shr-long v2, v0, p4

    .line 100
    long-to-int p4, v2

    .line 101
    const-wide v2, 0xffffffffL

    .line 106
    and-long/2addr v0, v2

    .line 107
    long-to-int v0, v0

    .line 108
    invoke-virtual {p3, p4, p4, v0, v0}, Landroidx/compose/ui/unit/c$a;->b(IIII)J

    .line 111
    move-result-wide v1

    .line 112
    invoke-interface {p2, v1, v2}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 115
    move-result-object p2

    .line 116
    iget-object p3, p0, Landroidx/compose/foundation/text/modifiers/l0;->x:Ljava/util/Map;

    .line 118
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 121
    new-instance v1, Landroidx/compose/foundation/text/modifiers/j0;

    .line 123
    invoke-direct {v1, p2}, Landroidx/compose/foundation/text/modifiers/j0;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 126
    invoke-interface {p1, p4, v0, p3, v1}, Landroidx/compose/ui/layout/h1;->k9(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;

    .line 129
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 130
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 133
    return-object p1

    .line 134
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 137
    throw p1
.end method

.method public j0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/l0;->tc(Landroidx/compose/ui/layout/b0;)Landroidx/compose/foundation/text/modifiers/j;

    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p3, p1}, Landroidx/compose/foundation/text/modifiers/j;->h(ILandroidx/compose/ui/unit/x;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public q0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/l0;->tc(Landroidx/compose/ui/layout/b0;)Landroidx/compose/foundation/text/modifiers/j;

    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p3, p1}, Landroidx/compose/foundation/text/modifiers/j;->h(ILandroidx/compose/ui/unit/x;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final qc(ZZZ)V
    .locals 9

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    if-nez p2, :cond_0

    .line 5
    if-eqz p3, :cond_1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->z:Landroidx/compose/ui/text/v4;

    .line 10
    :cond_1
    if-nez p2, :cond_2

    .line 12
    if-eqz p3, :cond_3

    .line 14
    :cond_2
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/l0;->sc()Landroidx/compose/foundation/text/modifiers/j;

    .line 17
    move-result-object v1

    .line 18
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/l0;->p:Ljava/lang/String;

    .line 20
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 22
    iget-object v4, p0, Landroidx/compose/foundation/text/modifiers/l0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 24
    iget v5, p0, Landroidx/compose/foundation/text/modifiers/l0;->s:I

    .line 26
    iget-boolean v6, p0, Landroidx/compose/foundation/text/modifiers/l0;->t:Z

    .line 28
    iget v7, p0, Landroidx/compose/foundation/text/modifiers/l0;->u:I

    .line 30
    iget v8, p0, Landroidx/compose/foundation/text/modifiers/l0;->v:I

    .line 32
    invoke-virtual/range {v1 .. v8}, Landroidx/compose/foundation/text/modifiers/j;->w(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZII)V

    .line 35
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_4

    .line 41
    goto :goto_0

    .line 42
    :cond_4
    if-nez p2, :cond_5

    .line 44
    if-eqz p1, :cond_6

    .line 46
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->A:Lkotlin/jvm/functions/Function1;

    .line 48
    if-eqz v0, :cond_6

    .line 50
    :cond_5
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->i1()V

    .line 57
    :cond_6
    if-nez p2, :cond_7

    .line 59
    if-eqz p3, :cond_8

    .line 61
    :cond_7
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->f1()V

    .line 68
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 71
    :cond_8
    if-eqz p1, :cond_9

    .line 73
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 76
    :cond_9
    :goto_0
    return-void
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 5
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->A:Lkotlin/jvm/functions/Function1;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/text/modifiers/f0;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/modifiers/f0;-><init>(Landroidx/compose/foundation/text/modifiers/l0;)V

    .line 10
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->A:Lkotlin/jvm/functions/Function1;

    .line 12
    :cond_0
    new-instance v1, Landroidx/compose/ui/text/f;

    .line 14
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/l0;->p:Ljava/lang/String;

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x2

    .line 18
    invoke-direct {v1, v2, v3, v4, v3}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 21
    invoke-static {p1, v1}, Landroidx/compose/ui/semantics/h0;->d2(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/f;)V

    .line 24
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/l0;->B:Landroidx/compose/foundation/text/modifiers/l0$a;

    .line 26
    if-eqz v1, :cond_1

    .line 28
    invoke-virtual {v1}, Landroidx/compose/foundation/text/modifiers/l0$a;->j()Z

    .line 31
    move-result v2

    .line 32
    invoke-static {p1, v2}, Landroidx/compose/ui/semantics/h0;->a2(Landroidx/compose/ui/semantics/k0;Z)V

    .line 35
    new-instance v2, Landroidx/compose/ui/text/f;

    .line 37
    invoke-virtual {v1}, Landroidx/compose/foundation/text/modifiers/l0$a;->i()Ljava/lang/String;

    .line 40
    move-result-object v1

    .line 41
    invoke-direct {v2, v1, v3, v4, v3}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 44
    invoke-static {p1, v2}, Landroidx/compose/ui/semantics/h0;->i2(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/f;)V

    .line 47
    :cond_1
    new-instance v1, Landroidx/compose/foundation/text/modifiers/g0;

    .line 49
    invoke-direct {v1, p0}, Landroidx/compose/foundation/text/modifiers/g0;-><init>(Landroidx/compose/foundation/text/modifiers/l0;)V

    .line 52
    const/4 v2, 0x1

    .line 53
    invoke-static {p1, v3, v1, v2, v3}, Landroidx/compose/ui/semantics/h0;->k2(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 56
    new-instance v1, Landroidx/compose/foundation/text/modifiers/h0;

    .line 58
    invoke-direct {v1, p0}, Landroidx/compose/foundation/text/modifiers/h0;-><init>(Landroidx/compose/foundation/text/modifiers/l0;)V

    .line 61
    invoke-static {p1, v3, v1, v2, v3}, Landroidx/compose/ui/semantics/h0;->q2(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 64
    new-instance v1, Landroidx/compose/foundation/text/modifiers/i0;

    .line 66
    invoke-direct {v1, p0}, Landroidx/compose/foundation/text/modifiers/i0;-><init>(Landroidx/compose/foundation/text/modifiers/l0;)V

    .line 69
    invoke-static {p1, v3, v1, v2, v3}, Landroidx/compose/ui/semantics/h0;->f(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 72
    invoke-static {p1, v3, v0, v2, v3}, Landroidx/compose/ui/semantics/h0;->r0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 75
    return-void
.end method

.method public final zc(Landroidx/compose/ui/graphics/o2;Landroidx/compose/ui/text/v4;)Z
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/o2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/l0;->w:Landroidx/compose/ui/graphics/o2;

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/l0;->w:Landroidx/compose/ui/graphics/o2;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-object p1, p0, Landroidx/compose/foundation/text/modifiers/l0;->q:Landroidx/compose/ui/text/v4;

    .line 13
    invoke-virtual {p2, p1}, Landroidx/compose/ui/text/v4;->Z(Landroidx/compose/ui/text/v4;)Z

    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return p1

    .line 22
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 23
    return p1
.end method

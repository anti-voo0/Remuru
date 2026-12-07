.class public final Landroidx/compose/foundation/text/input/internal/d7;
.super Ljava/lang/Object;
.source "TextLayoutState.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextLayoutState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutState.kt\nandroidx/compose/foundation/text/input/internal/TextLayoutState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,266:1\n118#2:267\n85#3:268\n85#3:269\n117#3,2:270\n85#3:272\n117#3,2:273\n85#3:275\n117#3,2:276\n85#3:278\n117#3,2:279\n69#4:281\n65#4:284\n65#4:287\n70#5:282\n60#5:285\n60#5:288\n23#6:283\n23#6:286\n23#6:289\n*S KotlinDebug\n*F\n+ 1 TextLayoutState.kt\nandroidx/compose/foundation/text/input/internal/TextLayoutState\n*L\n79#1:267\n45#1:268\n74#1:269\n74#1:270,2\n75#1:272\n75#1:273,2\n76#1:275\n76#1:276,2\n79#1:278\n79#1:279,2\n182#1:281\n183#1:284\n184#1:287\n182#1:282\n183#1:285\n184#1:288\n182#1:283\n183#1:286\n184#1:289\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ-\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00082\u0006\u0010!\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010$\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001bH\u0000\u00a2\u0006\u0004\u0008$\u0010%R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(RC\u00102\u001a#\u0012\u0004\u0012\u00020\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+\u0012\u0004\u0012\u00020\r\u0018\u00010*\u00a2\u0006\u0002\u0008,8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u0010-\u001a\u0004\u0008.\u0010/\"\u0004\u00080\u00101R\u001d\u00106\u001a\u0004\u0018\u00010\u00188FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00083\u0010(\u001a\u0004\u00084\u00105R/\u0010?\u001a\u0004\u0018\u0001072\u0008\u00108\u001a\u0004\u0018\u0001078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010>R/\u0010B\u001a\u0004\u0018\u0001072\u0008\u00108\u001a\u0004\u0018\u0001078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008@\u0010:\u001a\u0004\u00089\u0010<\"\u0004\u0008A\u0010>R/\u0010D\u001a\u0004\u0018\u0001072\u0008\u00108\u001a\u0004\u0018\u0001078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00084\u0010:\u001a\u0004\u0008@\u0010<\"\u0004\u0008C\u0010>R+\u0010J\u001a\u00020E2\u0006\u00108\u001a\u00020E8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008F\u0010:\u001a\u0004\u0008F\u0010G\"\u0004\u0008H\u0010IR\u0017\u0010N\u001a\u00020K8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010L\u001a\u0004\u00083\u0010M\u00a8\u0006O"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/ui/text/v4;",
        "textStyle",
        "",
        "singleLine",
        "softWrap",
        "Landroidx/compose/foundation/text/m5;",
        "keyboardOptions",
        "",
        "t",
        "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZZLandroidx/compose/foundation/text/m5;)V",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/text/m4;",
        "m",
        "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;J)Landroidx/compose/ui/text/m4;",
        "Lo0/g;",
        "position",
        "coerceInVisibleBounds",
        "",
        "h",
        "(JZ)I",
        "offset",
        "l",
        "(J)Z",
        "b",
        "(J)J",
        "Landroidx/compose/foundation/text/input/internal/u6;",
        "a",
        "Landroidx/compose/foundation/text/input/internal/u6;",
        "layoutCache",
        "Lkotlin/Function2;",
        "Lkotlin/Function0;",
        "Lkotlin/ExtensionFunctionType;",
        "Lkotlin/jvm/functions/Function2;",
        "j",
        "()Lkotlin/jvm/functions/Function2;",
        "r",
        "(Lkotlin/jvm/functions/Function2;)V",
        "onTextLayout",
        "c",
        "f",
        "()Landroidx/compose/ui/text/m4;",
        "layoutResult",
        "Landroidx/compose/ui/layout/j0;",
        "<set-?>",
        "d",
        "Landroidx/compose/runtime/e5;",
        "k",
        "()Landroidx/compose/ui/layout/j0;",
        "s",
        "(Landroidx/compose/ui/layout/j0;)V",
        "textLayoutNodeCoordinates",
        "e",
        "o",
        "coreNodeCoordinates",
        "p",
        "decoratorNodeCoordinates",
        "Landroidx/compose/ui/unit/i;",
        "g",
        "()F",
        "q",
        "(F)V",
        "minHeightForSingleLineField",
        "Landroidx/compose/foundation/relocation/a;",
        "Landroidx/compose/foundation/relocation/a;",
        "()Landroidx/compose/foundation/relocation/a;",
        "bringIntoViewRequester",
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
        "SMAP\nTextLayoutState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutState.kt\nandroidx/compose/foundation/text/input/internal/TextLayoutState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,266:1\n118#2:267\n85#3:268\n85#3:269\n117#3,2:270\n85#3:272\n117#3,2:273\n85#3:275\n117#3,2:276\n85#3:278\n117#3,2:279\n69#4:281\n65#4:284\n65#4:287\n70#5:282\n60#5:285\n60#5:288\n23#6:283\n23#6:286\n23#6:289\n*S KotlinDebug\n*F\n+ 1 TextLayoutState.kt\nandroidx/compose/foundation/text/input/internal/TextLayoutState\n*L\n79#1:267\n45#1:268\n74#1:269\n74#1:270,2\n75#1:272\n75#1:273,2\n76#1:275\n76#1:276,2\n79#1:278\n79#1:279,2\n182#1:281\n183#1:284\n184#1:287\n182#1:282\n183#1:285\n184#1:288\n182#1:283\n183#1:286\n184#1:289\n*E\n"
    }
.end annotation


# static fields
.field public static final i:I = 0x8


# instance fields
.field private a:Landroidx/compose/foundation/text/input/internal/u6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "-",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/text/m4;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/text/input/internal/u6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/foundation/relocation/a;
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

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/foundation/text/input/internal/u6;

    .line 6
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/u6;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->a:Landroidx/compose/foundation/text/input/internal/u6;

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->c:Landroidx/compose/foundation/text/input/internal/u6;

    .line 13
    invoke-static {}, Landroidx/compose/runtime/t8;->o()Landroidx/compose/runtime/r8;

    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-static {v1, v0}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->d:Landroidx/compose/runtime/e5;

    .line 24
    invoke-static {}, Landroidx/compose/runtime/t8;->o()Landroidx/compose/runtime/r8;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {v1, v0}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->e:Landroidx/compose/runtime/e5;

    .line 34
    invoke-static {}, Landroidx/compose/runtime/t8;->o()Landroidx/compose/runtime/r8;

    .line 37
    move-result-object v0

    .line 38
    invoke-static {v1, v0}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->f:Landroidx/compose/runtime/e5;

    .line 44
    const/4 v0, 0x0

    .line 45
    int-to-float v0, v0

    .line 46
    invoke-static {v0}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 49
    move-result-object v0

    .line 50
    const/4 v2, 0x2

    .line 51
    invoke-static {v0, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->g:Landroidx/compose/runtime/e5;

    .line 57
    invoke-static {}, Landroidx/compose/foundation/relocation/e;->a()Landroidx/compose/foundation/relocation/a;

    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->h:Landroidx/compose/foundation/relocation/a;

    .line 63
    return-void
.end method

.method public static a(Landroidx/compose/foundation/text/input/internal/d7;)Landroidx/compose/ui/text/m4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/d7;->a:Landroidx/compose/foundation/text/input/internal/u6;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/u6;->a0()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/foundation/text/input/internal/d7;JZILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p3, 0x1

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/d7;->h(JZ)I

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private static final n(Landroidx/compose/foundation/text/input/internal/d7;)Landroidx/compose/ui/text/m4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/d7;->a:Landroidx/compose/foundation/text/input/internal/u6;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/u6;->a0()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final b(J)J
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/d7;->k()Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/d7;->e()Landroidx/compose/ui/layout/j0;

    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_1

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x2

    .line 22
    invoke-static {v1, v0, v3, v4, v2}, Landroidx/compose/ui/layout/j0;->T(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;ZILjava/lang/Object;)Lo0/j;

    .line 25
    move-result-object v2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 35
    move-result-object v2

    .line 36
    :cond_1
    :goto_0
    if-nez v2, :cond_3

    .line 38
    :cond_2
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 46
    move-result-object v2

    .line 47
    :cond_3
    invoke-static {p1, p2, v2}, Landroidx/compose/foundation/text/input/internal/e7;->a(JLo0/j;)J

    .line 50
    move-result-wide p1

    .line 51
    return-wide p1
.end method

.method public final c()Landroidx/compose/foundation/relocation/a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->h:Landroidx/compose/foundation/relocation/a;

    .line 3
    return-object v0
.end method

.method public final d()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/layout/j0;

    .line 9
    return-object v0
.end method

.method public final e()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->f:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/layout/j0;

    .line 9
    return-object v0
.end method

.method public final f()Landroidx/compose/ui/text/m4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->c:Landroidx/compose/foundation/text/input/internal/u6;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/u6;->a0()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final g()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/unit/i;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/unit/i;->u()F

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final h(JZ)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->c:Landroidx/compose/foundation/text/input/internal/u6;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/u6;->a0()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 p1, -0x1

    .line 10
    return p1

    .line 11
    :cond_0
    if-eqz p3, :cond_1

    .line 13
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/d7;->b(J)J

    .line 16
    move-result-wide p1

    .line 17
    :cond_1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/e7;->b(Landroidx/compose/foundation/text/input/internal/d7;J)J

    .line 20
    move-result-wide p1

    .line 21
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/text/m4;->y(J)I

    .line 24
    move-result p1

    .line 25
    return p1
.end method

.method public final j()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/e;",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/text/m4;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->b:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final k()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/layout/j0;

    .line 9
    return-object v0
.end method

.method public final l(J)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->c:Landroidx/compose/foundation/text/input/internal/u6;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/u6;->a0()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/d7;->b(J)J

    .line 13
    move-result-wide p1

    .line 14
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/e7;->b(Landroidx/compose/foundation/text/input/internal/d7;J)J

    .line 17
    move-result-wide p1

    .line 18
    const-wide v1, 0xffffffffL

    .line 23
    and-long/2addr v1, p1

    .line 24
    long-to-int v1, v1

    .line 25
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 28
    move-result v1

    .line 29
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/m4;->s(F)I

    .line 32
    move-result v1

    .line 33
    const/16 v2, 0x20

    .line 35
    shr-long/2addr p1, v2

    .line 36
    long-to-int p1, p1

    .line 37
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 40
    move-result p2

    .line 41
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/m4;->t(I)F

    .line 44
    move-result v2

    .line 45
    cmpl-float p2, p2, v2

    .line 47
    if-ltz p2, :cond_1

    .line 49
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 52
    move-result p1

    .line 53
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/m4;->u(I)F

    .line 56
    move-result p2

    .line 57
    cmpg-float p1, p1, p2

    .line 59
    if-gtz p1, :cond_1

    .line 61
    const/4 p1, 0x1

    .line 62
    return p1

    .line 63
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 64
    return p1
.end method

.method public final m(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;J)Landroidx/compose/ui/text/m4;
    .locals 6
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->a:Landroidx/compose/foundation/text/input/internal/u6;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-wide v4, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/u6;->b0(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;J)Landroidx/compose/ui/text/m4;

    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/d7;->b:Lkotlin/jvm/functions/Function2;

    .line 13
    if-eqz p2, :cond_0

    .line 15
    new-instance p3, Landroidx/compose/foundation/text/input/internal/c7;

    .line 17
    invoke-direct {p3, p0}, Landroidx/compose/foundation/text/input/internal/c7;-><init>(Landroidx/compose/foundation/text/input/internal/d7;)V

    .line 20
    invoke-interface {p2, v1, p3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    :cond_0
    return-object p1
.end method

.method public final o(Landroidx/compose/ui/layout/j0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final p(Landroidx/compose/ui/layout/j0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->f:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final q(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final r(Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "-",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/text/m4;",
            ">;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/d7;->b:Lkotlin/jvm/functions/Function2;

    .line 3
    return-void
.end method

.method public final s(Landroidx/compose/ui/layout/j0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final t(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZZLandroidx/compose/foundation/text/m5;)V
    .locals 6
    .param p1    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d7;->a:Landroidx/compose/foundation/text/input/internal/u6;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v5, p5

    .line 8
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/u6;->g0(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZZLandroidx/compose/foundation/text/m5;)V

    .line 11
    return-void
.end method

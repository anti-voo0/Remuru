.class final Landroidx/compose/foundation/text/v4;
.super Landroidx/compose/ui/g0$d;
.source "HeightInLinesModifier.kt"

# interfaces
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/s1;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nHeightInLinesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,360:1\n109#2,5:361\n109#2,5:366\n59#3:371\n59#3:373\n90#4:372\n90#4:374\n*S KotlinDebug\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesNode\n*L\n138#1:361,5\n141#1:366,5\n254#1:371\n264#1:373\n254#1:372\n264#1:374\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\u0010\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\'\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u0014J#\u0010#\u001a\u00020\"*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010%\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008%\u0010\u0014J\u000f\u0010&\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008&\u0010\u0014J\u000f\u0010\'\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\'\u0010\u0014J\u000f\u0010(\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008(\u0010\u0014J%\u0010)\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008)\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u0016\u0010\u0008\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0016\u00104\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u0010-R\u0016\u00106\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u0010-R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u0010+R\u001e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u001a\u0010>\u001a\u00020/8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008;\u00101\u001a\u0004\u0008<\u0010=\u00a8\u0006?"
    }
    d2 = {
        "Landroidx/compose/foundation/text/v4;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/s1;",
        "Landroidx/compose/ui/text/v4;",
        "textStyle",
        "",
        "minLines",
        "maxLines",
        "<init>",
        "(Landroidx/compose/ui/text/v4;II)V",
        "pc",
        "()Landroidx/compose/ui/text/v4;",
        "Landroidx/compose/runtime/d9;",
        "",
        "oc",
        "()Landroidx/compose/runtime/d9;",
        "",
        "mc",
        "()V",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "resolvedStyle",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "jc",
        "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;)V",
        "Pb",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "X7",
        "u7",
        "r0",
        "Qb",
        "qc",
        "p",
        "Landroidx/compose/ui/text/v4;",
        "q",
        "I",
        "r",
        "",
        "s",
        "Z",
        "dirty",
        "t",
        "precomputedMinLinesHeight",
        "u",
        "precomputedMaxLinesHeight",
        "v",
        "w",
        "Landroidx/compose/runtime/d9;",
        "fontResolutionState",
        "x",
        "Ib",
        "()Z",
        "shouldAutoInvalidate",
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
        "SMAP\nHeightInLinesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,360:1\n109#2,5:361\n109#2,5:366\n59#3:371\n59#3:373\n90#4:372\n90#4:374\n*S KotlinDebug\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesNode\n*L\n138#1:361,5\n141#1:366,5\n254#1:371\n264#1:373\n254#1:372\n264#1:374\n*E\n"
    }
.end annotation


# instance fields
.field private p:Landroidx/compose/ui/text/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:I

.field private r:I

.field private s:Z

.field private t:I

.field private u:I

.field private v:Landroidx/compose/ui/text/v4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final x:Z


# direct methods
.method public constructor <init>(Landroidx/compose/ui/text/v4;II)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/v4;->p:Landroidx/compose/ui/text/v4;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/text/v4;->q:I

    .line 8
    iput p3, p0, Landroidx/compose/foundation/text/v4;->r:I

    .line 10
    const/4 p1, -0x1

    .line 11
    iput p1, p0, Landroidx/compose/foundation/text/v4;->t:I

    .line 13
    iput p1, p0, Landroidx/compose/foundation/text/v4;->u:I

    .line 15
    return-void
.end method

.method public static synthetic gc(Landroidx/compose/foundation/text/v4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/v4;->lc(Landroidx/compose/foundation/text/v4;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic hc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/v4;->kc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic ic(Landroidx/compose/foundation/text/v4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/v4;->nc(Landroidx/compose/foundation/text/v4;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final jc(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;)V
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/text/z6;->d()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-static {p2, p1, p3, v0, v1}, Landroidx/compose/foundation/text/z6;->a(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/lang/String;I)J

    .line 9
    move-result-wide v2

    .line 10
    const-wide v4, 0xffffffffL

    .line 15
    and-long/2addr v2, v4

    .line 16
    long-to-int v0, v2

    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    invoke-static {}, Landroidx/compose/foundation/text/z6;->d()Ljava/lang/String;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    const/16 v3, 0xa

    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 34
    invoke-static {}, Landroidx/compose/foundation/text/z6;->d()Ljava/lang/String;

    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    move-result-object v2

    .line 45
    const/4 v3, 0x2

    .line 46
    invoke-static {p2, p1, p3, v2, v3}, Landroidx/compose/foundation/text/z6;->a(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/lang/String;I)J

    .line 49
    move-result-wide p1

    .line 50
    and-long/2addr p1, v4

    .line 51
    long-to-int p1, p1

    .line 52
    sub-int/2addr p1, v0

    .line 53
    iget p2, p0, Landroidx/compose/foundation/text/v4;->q:I

    .line 55
    const/4 p3, -0x1

    .line 56
    if-ne p2, v1, :cond_0

    .line 58
    move p2, p3

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-static {p2, v1, p1, v0}, Landroidx/compose/foundation/text/u4;->a(IIII)I

    .line 63
    move-result p2

    .line 64
    :goto_0
    iput p2, p0, Landroidx/compose/foundation/text/v4;->t:I

    .line 66
    iget p2, p0, Landroidx/compose/foundation/text/v4;->r:I

    .line 68
    const v2, 0x7fffffff

    .line 71
    if-ne p2, v2, :cond_1

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    invoke-static {p2, v1, p1, v0}, Landroidx/compose/foundation/text/u4;->a(IIII)I

    .line 77
    move-result p3

    .line 78
    :goto_1
    iput p3, p0, Landroidx/compose/foundation/text/v4;->u:I

    .line 80
    return-void
.end method

.method private static final kc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method private static final lc(Landroidx/compose/foundation/text/v4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/v4;->oc()Landroidx/compose/runtime/d9;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
.end method

.method private final mc()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/v4;->w:Landroidx/compose/runtime/d9;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/text/s4;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/s4;-><init>(Landroidx/compose/foundation/text/v4;)V

    .line 10
    invoke-static {p0, v0}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Landroidx/compose/foundation/text/v4;->s:Z

    .line 16
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->f1()V

    .line 23
    return-void
.end method

.method private static final nc(Landroidx/compose/foundation/text/v4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/v4;->oc()Landroidx/compose/runtime/d9;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
.end method

.method private final oc()Landroidx/compose/runtime/d9;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/v4;->w:Landroidx/compose/runtime/d9;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "Font resolution state is not set."

    .line 8
    invoke-static {v0}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 11
    move-result-object v0

    .line 12
    throw v0
.end method

.method private final pc()Landroidx/compose/ui/text/v4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/v4;->v:Landroidx/compose/ui/text/v4;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "Resolved style is not set."

    .line 8
    invoke-static {v0}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 11
    move-result-object v0

    .line 12
    throw v0
.end method


# virtual methods
.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/v4;->x:Z

    .line 3
    return v0
.end method

.method public Pb()V
    .locals 5

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->o()Landroidx/compose/runtime/g6;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/ui/text/font/y$b;

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/text/v4;->p:Landroidx/compose/ui/text/v4;

    .line 13
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 20
    move-result-object v2

    .line 21
    invoke-static {v1, v2}, Landroidx/compose/ui/text/w4;->d(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/v4;

    .line 24
    move-result-object v1

    .line 25
    iput-object v1, p0, Landroidx/compose/foundation/text/v4;->v:Landroidx/compose/ui/text/v4;

    .line 27
    invoke-direct {p0}, Landroidx/compose/foundation/text/v4;->pc()Landroidx/compose/ui/text/v4;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Landroidx/compose/ui/text/v4;->v()Landroidx/compose/ui/text/font/y;

    .line 34
    move-result-object v1

    .line 35
    invoke-direct {p0}, Landroidx/compose/foundation/text/v4;->pc()Landroidx/compose/ui/text/v4;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Landroidx/compose/ui/text/v4;->A()Landroidx/compose/ui/text/font/v0;

    .line 42
    move-result-object v2

    .line 43
    if-nez v2, :cond_0

    .line 45
    sget-object v2, Landroidx/compose/ui/text/font/v0;->b:Landroidx/compose/ui/text/font/v0$a;

    .line 47
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {}, Landroidx/compose/ui/text/font/v0;->g()Landroidx/compose/ui/text/font/v0;

    .line 53
    move-result-object v2

    .line 54
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/v4;->pc()Landroidx/compose/ui/text/v4;

    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v3}, Landroidx/compose/ui/text/v4;->y()Landroidx/compose/ui/text/font/q0;

    .line 61
    move-result-object v3

    .line 62
    if-eqz v3, :cond_1

    .line 64
    invoke-virtual {v3}, Landroidx/compose/ui/text/font/q0;->j()I

    .line 67
    move-result v3

    .line 68
    goto :goto_0

    .line 69
    :cond_1
    sget-object v3, Landroidx/compose/ui/text/font/q0;->b:Landroidx/compose/ui/text/font/q0$a;

    .line 71
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    invoke-static {}, Landroidx/compose/ui/text/font/q0;->b()I

    .line 77
    move-result v3

    .line 78
    :goto_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/v4;->pc()Landroidx/compose/ui/text/v4;

    .line 81
    move-result-object v4

    .line 82
    invoke-virtual {v4}, Landroidx/compose/ui/text/v4;->z()Landroidx/compose/ui/text/font/r0;

    .line 85
    move-result-object v4

    .line 86
    if-eqz v4, :cond_2

    .line 88
    invoke-virtual {v4}, Landroidx/compose/ui/text/font/r0;->n()I

    .line 91
    move-result v4

    .line 92
    goto :goto_1

    .line 93
    :cond_2
    sget-object v4, Landroidx/compose/ui/text/font/r0;->b:Landroidx/compose/ui/text/font/r0$a;

    .line 95
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    invoke-static {}, Landroidx/compose/ui/text/font/r0;->a()I

    .line 101
    move-result v4

    .line 102
    :goto_1
    invoke-interface {v0, v1, v2, v3, v4}, Landroidx/compose/ui/text/font/y$b;->b(Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;II)Landroidx/compose/runtime/d9;

    .line 105
    move-result-object v0

    .line 106
    iput-object v0, p0, Landroidx/compose/foundation/text/v4;->w:Landroidx/compose/runtime/d9;

    .line 108
    new-instance v0, Landroidx/compose/foundation/text/r4;

    .line 110
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/r4;-><init>(Landroidx/compose/foundation/text/v4;)V

    .line 113
    invoke-static {p0, v0}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 116
    const/4 v0, 0x1

    .line 117
    iput-boolean v0, p0, Landroidx/compose/foundation/text/v4;->s:Z

    .line 119
    return-void
.end method

.method public Qb()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/foundation/text/v4;->v:Landroidx/compose/ui/text/v4;

    .line 4
    iput-object v0, p0, Landroidx/compose/foundation/text/v4;->w:Landroidx/compose/runtime/d9;

    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Landroidx/compose/foundation/text/v4;->s:Z

    .line 9
    return-void
.end method

.method public X7()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/v4;->mc()V

    .line 4
    return-void
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 10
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
    iget-boolean v0, p0, Landroidx/compose/foundation/text/v4;->s:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/compose/foundation/text/v4;->pc()Landroidx/compose/ui/text/v4;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Landroidx/compose/ui/platform/o1;->o()Landroidx/compose/runtime/g6;

    .line 12
    move-result-object v1

    .line 13
    invoke-static {p0, v1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/compose/ui/text/font/y$b;

    .line 19
    invoke-direct {p0, p1, v0, v1}, Landroidx/compose/foundation/text/v4;->jc(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;)V

    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p0, Landroidx/compose/foundation/text/v4;->s:Z

    .line 25
    :cond_0
    iget v0, p0, Landroidx/compose/foundation/text/v4;->t:I

    .line 27
    const/4 v1, -0x1

    .line 28
    if-eq v0, v1, :cond_1

    .line 30
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 33
    move-result v2

    .line 34
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 37
    move-result v3

    .line 38
    invoke-static {v0, v2, v3}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 41
    move-result v0

    .line 42
    :goto_0
    move v6, v0

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 47
    move-result v0

    .line 48
    goto :goto_0

    .line 49
    :goto_1
    iget v0, p0, Landroidx/compose/foundation/text/v4;->u:I

    .line 51
    if-eq v0, v1, :cond_2

    .line 53
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 56
    move-result v1

    .line 57
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 60
    move-result v2

    .line 61
    invoke-static {v0, v1, v2}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 64
    move-result v0

    .line 65
    :goto_2
    move v7, v0

    .line 66
    goto :goto_3

    .line 67
    :cond_2
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 70
    move-result v0

    .line 71
    goto :goto_2

    .line 72
    :goto_3
    const/4 v4, 0x0

    .line 73
    const/4 v5, 0x0

    .line 74
    const/4 v8, 0x3

    .line 75
    const/4 v9, 0x0

    .line 76
    move-wide v2, p3

    .line 77
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 80
    move-result-wide p3

    .line 81
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 84
    move-result-object p2

    .line 85
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 88
    move-result v1

    .line 89
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 92
    move-result v2

    .line 93
    new-instance v4, Landroidx/compose/foundation/text/t4;

    .line 95
    invoke-direct {v4, p2}, Landroidx/compose/foundation/text/t4;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 98
    const/4 v6, 0x0

    .line 99
    const/4 v3, 0x0

    .line 100
    const/4 v5, 0x4

    .line 101
    move-object v0, p1

    .line 102
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 105
    move-result-object p1

    .line 106
    return-object p1
.end method

.method public final qc(Landroidx/compose/ui/text/v4;II)V
    .locals 1
    .param p1    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/v4;->p:Landroidx/compose/ui/text/v4;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget v0, p0, Landroidx/compose/foundation/text/v4;->q:I

    .line 11
    if-ne v0, p2, :cond_1

    .line 13
    iget v0, p0, Landroidx/compose/foundation/text/v4;->r:I

    .line 15
    if-eq v0, p3, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void

    .line 19
    :cond_1
    :goto_0
    iput-object p1, p0, Landroidx/compose/foundation/text/v4;->p:Landroidx/compose/ui/text/v4;

    .line 21
    iput p2, p0, Landroidx/compose/foundation/text/v4;->q:I

    .line 23
    iput p3, p0, Landroidx/compose/foundation/text/v4;->r:I

    .line 25
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 32
    move-result-object p2

    .line 33
    invoke-static {p1, p2}, Landroidx/compose/ui/text/w4;->d(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/v4;

    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Landroidx/compose/foundation/text/v4;->v:Landroidx/compose/ui/text/v4;

    .line 39
    const/4 p1, 0x1

    .line 40
    iput-boolean p1, p0, Landroidx/compose/foundation/text/v4;->s:Z

    .line 42
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->f1()V

    .line 49
    return-void
.end method

.method public r0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/text/v4;->s:Z

    .line 4
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->f1()V

    .line 11
    return-void
.end method

.method public u7()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/v4;->p:Landroidx/compose/ui/text/v4;

    .line 3
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/w4;->d(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/v4;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/compose/foundation/text/v4;->v:Landroidx/compose/ui/text/v4;

    .line 17
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Landroidx/compose/foundation/text/v4;->s:Z

    .line 20
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->f1()V

    .line 27
    return-void
.end method

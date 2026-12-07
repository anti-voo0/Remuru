.class public final Landroidx/compose/ui/graphics/vector/u;
.super Landroidx/compose/ui/graphics/painter/e;
.source "VectorPainter.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nVectorPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainter\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,469:1\n85#2:470\n117#2,2:471\n85#2:473\n117#2,2:474\n85#2:476\n117#2,2:477\n257#3:479\n258#3:500\n167#4,6:480\n249#4,14:486\n*S KotlinDebug\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainter\n*L\n188#1:470\n188#1:471,2\n190#1:473\n190#1:474,2\n224#1:476\n224#1:477,2\n236#1:479\n236#1:500\n236#1:480,6\n236#1:486,14\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u001a\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001B\u0013\u0008\u0000\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0013\u0010\u0008\u001a\u00020\u0007*\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u000c2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R+\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\"\u0004\u0008\u0019\u0010\u001aR+\u0010!\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u000c8@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010\u0016\u001a\u0004\u0008\u001d\u0010\u001e\"\u0004\u0008\u001f\u0010 R\u001a\u0010\'\u001a\u00020\"8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,\"\u0004\u0008-\u0010.R+\u00104\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00078B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u0016\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R\u0016\u00107\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u0018\u00109\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u00108R(\u0010?\u001a\u0004\u0018\u00010\u000f2\u0008\u0010:\u001a\u0004\u0018\u00010\u000f8@@@X\u0080\u000e\u00a2\u0006\u000c\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010>R$\u0010B\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u00138@@@X\u0080\u000e\u00a2\u0006\u000c\u001a\u0004\u0008@\u0010\u0018\"\u0004\u0008A\u0010\u001aR$\u0010H\u001a\u00020C2\u0006\u0010:\u001a\u00020C8@@@X\u0080\u000e\u00a2\u0006\u000c\u001a\u0004\u0008D\u0010E\"\u0004\u0008F\u0010GR\u0014\u0010L\u001a\u00020I8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010KR\u0014\u0010M\u001a\u00020\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u0018\u00a8\u0006N"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/vector/u;",
        "Landroidx/compose/ui/graphics/painter/e;",
        "Landroidx/compose/ui/graphics/vector/c;",
        "root",
        "<init>",
        "(Landroidx/compose/ui/graphics/vector/c;)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "",
        "l",
        "(Landroidx/compose/ui/graphics/drawscope/f;)V",
        "",
        "alpha",
        "",
        "a",
        "(F)Z",
        "Landroidx/compose/ui/graphics/i2;",
        "colorFilter",
        "b",
        "(Landroidx/compose/ui/graphics/i2;)Z",
        "Lo0/n;",
        "<set-?>",
        "h",
        "Landroidx/compose/runtime/e5;",
        "u",
        "()J",
        "D",
        "(J)V",
        "size",
        "i",
        "n",
        "()Z",
        "y",
        "(Z)V",
        "autoMirror",
        "Landroidx/compose/ui/graphics/vector/n;",
        "j",
        "Landroidx/compose/ui/graphics/vector/n;",
        "v",
        "()Landroidx/compose/ui/graphics/vector/n;",
        "vector",
        "Landroidx/compose/runtime/l0;",
        "k",
        "Landroidx/compose/runtime/l0;",
        "p",
        "()Landroidx/compose/runtime/l0;",
        "z",
        "(Landroidx/compose/runtime/l0;)V",
        "composition",
        "r",
        "()Lkotlin/Unit;",
        "A",
        "(Lkotlin/Unit;)V",
        "drawInvalidation",
        "m",
        "F",
        "currentAlpha",
        "Landroidx/compose/ui/graphics/i2;",
        "currentColorFilter",
        "value",
        "s",
        "()Landroidx/compose/ui/graphics/i2;",
        "B",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "intrinsicColorFilter",
        "x",
        "E",
        "viewportSize",
        "",
        "t",
        "()Ljava/lang/String;",
        "C",
        "(Ljava/lang/String;)V",
        "name",
        "Landroidx/compose/ui/graphics/m3;",
        "o",
        "()I",
        "bitmapConfig",
        "intrinsicSize",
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
        "SMAP\nVectorPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainter\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,469:1\n85#2:470\n117#2,2:471\n85#2:473\n117#2,2:474\n85#2:476\n117#2,2:477\n257#3:479\n258#3:500\n167#4,6:480\n249#4,14:486\n*S KotlinDebug\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainter\n*L\n188#1:470\n188#1:471,2\n190#1:473\n190#1:474,2\n224#1:476\n224#1:477,2\n236#1:479\n236#1:500\n236#1:480,6\n236#1:486,14\n*E\n"
    }
.end annotation


# static fields
.field public static final o:I = 0x8


# instance fields
.field private final h:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/ui/graphics/vector/n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:Landroidx/compose/runtime/l0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final l:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private m:F

.field private n:Landroidx/compose/ui/graphics/i2;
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

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Landroidx/compose/ui/graphics/vector/u;-><init>(Landroidx/compose/ui/graphics/vector/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/graphics/vector/c;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/graphics/vector/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/graphics/painter/e;-><init>()V

    .line 3
    sget-object v0, Lo0/n;->b:Lo0/n$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {}, Lo0/n;->b()J

    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lo0/n;->c(J)Lo0/n;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {v0, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->h:Landroidx/compose/runtime/e5;

    .line 6
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->i:Landroidx/compose/runtime/e5;

    .line 7
    new-instance v0, Landroidx/compose/ui/graphics/vector/n;

    invoke-direct {v0, p1}, Landroidx/compose/ui/graphics/vector/n;-><init>(Landroidx/compose/ui/graphics/vector/c;)V

    .line 8
    new-instance p1, Landroidx/compose/ui/graphics/vector/u$a;

    invoke-direct {p1, p0}, Landroidx/compose/ui/graphics/vector/u$a;-><init>(Landroidx/compose/ui/graphics/vector/u;)V

    invoke-virtual {v0, p1}, Landroidx/compose/ui/graphics/vector/n;->q(Lkotlin/jvm/functions/Function0;)V

    .line 9
    iput-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->j:Landroidx/compose/ui/graphics/vector/n;

    .line 10
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-static {}, Landroidx/compose/runtime/t8;->o()Landroidx/compose/runtime/r8;

    move-result-object v0

    invoke-static {p1, v0}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/ui/graphics/vector/u;->l:Landroidx/compose/runtime/e5;

    const/high16 p1, 0x3f800000    # 1.0f

    .line 11
    iput p1, p0, Landroidx/compose/ui/graphics/vector/u;->m:F

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/vector/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 12
    new-instance p1, Landroidx/compose/ui/graphics/vector/c;

    invoke-direct {p1}, Landroidx/compose/ui/graphics/vector/c;-><init>()V

    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/graphics/vector/u;-><init>(Landroidx/compose/ui/graphics/vector/c;)V

    return-void
.end method

.method private final A(Lkotlin/Unit;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->l:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public static final synthetic m(Landroidx/compose/ui/graphics/vector/u;Lkotlin/Unit;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/graphics/vector/u;->A(Lkotlin/Unit;)V

    .line 4
    return-void
.end method

.method private final r()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->l:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object v0
.end method


# virtual methods
.method public final B(Landroidx/compose/ui/graphics/i2;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->j:Landroidx/compose/ui/graphics/vector/n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/graphics/vector/n;->p(Landroidx/compose/ui/graphics/i2;)V

    .line 6
    return-void
.end method

.method public final C(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->j:Landroidx/compose/ui/graphics/vector/n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/graphics/vector/n;->r(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public final D(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->h:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Lo0/n;->c(J)Lo0/n;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final E(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->j:Landroidx/compose/ui/graphics/vector/n;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/graphics/vector/n;->s(J)V

    .line 6
    return-void
.end method

.method protected a(F)Z
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/vector/u;->m:F

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1
.end method

.method protected b(Landroidx/compose/ui/graphics/i2;)Z
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/vector/u;->n:Landroidx/compose/ui/graphics/i2;

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1
.end method

.method public i()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/vector/u;->u()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method protected l(Landroidx/compose/ui/graphics/drawscope/f;)V
    .locals 10
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->j:Landroidx/compose/ui/graphics/vector/n;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/graphics/vector/u;->n:Landroidx/compose/ui/graphics/i2;

    .line 5
    if-nez v1, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/vector/n;->k()Landroidx/compose/ui/graphics/i2;

    .line 10
    move-result-object v1

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/vector/u;->n()Z

    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_1

    .line 17
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 20
    move-result-object v2

    .line 21
    sget-object v3, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 23
    if-ne v2, v3, :cond_1

    .line 25
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 28
    move-result-wide v2

    .line 29
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 32
    move-result-object v4

    .line 33
    invoke-interface {v4}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 36
    move-result-wide v5

    .line 37
    invoke-interface {v4}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 40
    move-result-object v7

    .line 41
    invoke-interface {v7}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 44
    :try_start_0
    invoke-interface {v4}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 47
    move-result-object v7

    .line 48
    const/high16 v8, -0x40800000    # -1.0f

    .line 50
    const/high16 v9, 0x3f800000    # 1.0f

    .line 52
    invoke-interface {v7, v8, v9, v2, v3}, Landroidx/compose/ui/graphics/drawscope/j;->g(FFJ)V

    .line 55
    iget v2, p0, Landroidx/compose/ui/graphics/vector/u;->m:F

    .line 57
    invoke-virtual {v0, p1, v2, v1}, Landroidx/compose/ui/graphics/vector/n;->i(Landroidx/compose/ui/graphics/drawscope/f;FLandroidx/compose/ui/graphics/i2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    invoke-static {v4, v5, v6}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    invoke-static {v4, v5, v6}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 68
    throw p1

    .line 69
    :cond_1
    iget v2, p0, Landroidx/compose/ui/graphics/vector/u;->m:F

    .line 71
    invoke-virtual {v0, p1, v2, v1}, Landroidx/compose/ui/graphics/vector/n;->i(Landroidx/compose/ui/graphics/drawscope/f;FLandroidx/compose/ui/graphics/i2;)V

    .line 74
    :goto_0
    invoke-direct {p0}, Landroidx/compose/ui/graphics/vector/u;->r()Lkotlin/Unit;

    .line 77
    return-void
.end method

.method public final n()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->i:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final o()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->j:Landroidx/compose/ui/graphics/vector/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/vector/n;->j()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final p()Landroidx/compose/runtime/l0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->k:Landroidx/compose/runtime/l0;

    .line 3
    return-object v0
.end method

.method public final s()Landroidx/compose/ui/graphics/i2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->j:Landroidx/compose/ui/graphics/vector/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/vector/n;->k()Landroidx/compose/ui/graphics/i2;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final t()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->j:Landroidx/compose/ui/graphics/vector/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/vector/n;->m()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final u()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->h:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/n;

    .line 9
    invoke-virtual {v0}, Lo0/n;->y()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final v()Landroidx/compose/ui/graphics/vector/n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->j:Landroidx/compose/ui/graphics/vector/n;

    .line 3
    return-object v0
.end method

.method public final x()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->j:Landroidx/compose/ui/graphics/vector/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/vector/n;->o()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final y(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/u;->i:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final z(Landroidx/compose/runtime/l0;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/l0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/vector/u;->k:Landroidx/compose/runtime/l0;

    .line 3
    return-void
.end method

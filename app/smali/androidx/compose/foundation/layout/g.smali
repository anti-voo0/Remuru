.class final Landroidx/compose/foundation/layout/g;
.super Landroidx/compose/ui/g0$d;
.source "AlignmentLine.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAlignmentLine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineOffsetTextUnitNode\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,364:1\n252#2:365\n252#2:366\n*S KotlinDebug\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineOffsetTextUnitNode\n*L\n296#1:365\n297#1:366\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tJ#\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u0019\u001a\u0004\u0008\u001f\u0010\u001b\"\u0004\u0008 \u0010\u001d\u00a8\u0006!"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/g;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/layout/a;",
        "alignmentLine",
        "Landroidx/compose/ui/unit/a0;",
        "before",
        "after",
        "<init>",
        "(Landroidx/compose/ui/layout/a;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "p",
        "Landroidx/compose/ui/layout/a;",
        "hc",
        "()Landroidx/compose/ui/layout/a;",
        "kc",
        "(Landroidx/compose/ui/layout/a;)V",
        "q",
        "J",
        "ic",
        "()J",
        "lc",
        "(J)V",
        "r",
        "gc",
        "jc",
        "foundation-layout"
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
        "SMAP\nAlignmentLine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineOffsetTextUnitNode\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,364:1\n252#2:365\n252#2:366\n*S KotlinDebug\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineOffsetTextUnitNode\n*L\n296#1:365\n297#1:366\n*E\n"
    }
.end annotation


# instance fields
.field private p:Landroidx/compose/ui/layout/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:J

.field private r:J


# direct methods
.method private constructor <init>(Landroidx/compose/ui/layout/a;JJ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/layout/g;->p:Landroidx/compose/ui/layout/a;

    .line 4
    iput-wide p2, p0, Landroidx/compose/foundation/layout/g;->q:J

    .line 5
    iput-wide p4, p0, Landroidx/compose/foundation/layout/g;->r:J

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/layout/a;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/foundation/layout/g;-><init>(Landroidx/compose/ui/layout/a;JJ)V

    return-void
.end method


# virtual methods
.method public final gc()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/layout/g;->r:J

    .line 3
    return-wide v0
.end method

.method public final hc()Landroidx/compose/ui/layout/a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/g;->p:Landroidx/compose/ui/layout/a;

    .line 3
    return-object v0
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
    iget-object v1, p0, Landroidx/compose/foundation/layout/g;->p:Landroidx/compose/ui/layout/a;

    .line 3
    iget-wide v2, p0, Landroidx/compose/foundation/layout/g;->q:J

    .line 5
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/a0;->l(J)J

    .line 8
    move-result-wide v2

    .line 9
    const-wide/16 v4, 0x0

    .line 11
    cmp-long v0, v2, v4

    .line 13
    if-nez v0, :cond_0

    .line 15
    sget-object v0, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    .line 23
    move-result v0

    .line 24
    :goto_0
    move v2, v0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget-wide v2, p0, Landroidx/compose/foundation/layout/g;->q:J

    .line 28
    invoke-interface {p1, v2, v3}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 31
    move-result v0

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    iget-wide v6, p0, Landroidx/compose/foundation/layout/g;->r:J

    .line 35
    const-wide v8, 0xff00000000L

    .line 40
    and-long/2addr v8, v6

    .line 41
    cmp-long v0, v8, v4

    .line 43
    if-nez v0, :cond_1

    .line 45
    sget-object v0, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    .line 53
    move-result v0

    .line 54
    :goto_2
    move-object v4, p2

    .line 55
    move-wide v5, p3

    .line 56
    move v3, v0

    .line 57
    move-object v0, p1

    .line 58
    goto :goto_3

    .line 59
    :cond_1
    invoke-interface {p1, v6, v7}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 62
    move-result v0

    .line 63
    goto :goto_2

    .line 64
    :goto_3
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/layout/c;->b(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/a;FFLandroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;

    .line 67
    move-result-object p1

    .line 68
    return-object p1
.end method

.method public final ic()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/layout/g;->q:J

    .line 3
    return-wide v0
.end method

.method public final jc(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/layout/g;->r:J

    .line 3
    return-void
.end method

.method public final kc(Landroidx/compose/ui/layout/a;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/g;->p:Landroidx/compose/ui/layout/a;

    .line 3
    return-void
.end method

.method public final lc(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/layout/g;->q:J

    .line 3
    return-void
.end method

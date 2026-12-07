.class public final Landroidx/compose/ui/node/q0;
.super Ljava/lang/Object;
.source "LayoutNodeLayoutDelegate.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLayoutNodeLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,498:1\n1#2:499\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0010\u0008\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u000f\u0010\n\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u0008J\u000f\u0010\u000b\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u0008J\r\u0010\u000c\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000c\u0010\u0008J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0008J\r\u0010\u0012\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0012\u0010\u0008J\r\u0010\u0013\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0013\u0010\u0008J\r\u0010\u0014\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0014\u0010\u0008J\r\u0010\u0015\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0015\u0010\u0008J\r\u0010\u0016\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0016\u0010\u0008R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\"\u0010 \u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010\u0012\u001a\u0004\u0008\u001c\u0010\u001d\"\u0004\u0008\u001e\u0010\u001fR\"\u0010$\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010\u0012\u001a\u0004\u0008\"\u0010\u001d\"\u0004\u0008#\u0010\u001fR\"\u0010,\u001a\u00020%8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008&\u0010\'\u001a\u0004\u0008(\u0010)\"\u0004\u0008*\u0010+R\"\u00100\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008-\u0010\u0012\u001a\u0004\u0008.\u0010\u001d\"\u0004\u0008/\u0010\u001fR\"\u00104\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u00081\u0010\u0012\u001a\u0004\u00082\u0010\u001d\"\u0004\u00083\u0010\u001fR\"\u00107\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010\u0012\u001a\u0004\u00085\u0010\u001d\"\u0004\u00086\u0010\u001fR\"\u0010=\u001a\u0002088\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010\u0016\u001a\u0004\u00089\u0010:\"\u0004\u0008;\u0010<R\"\u0010A\u001a\u0002088\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010\u0016\u001a\u0004\u0008?\u0010:\"\u0004\u0008@\u0010<R*\u0010E\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008C\u0010\u0012\u001a\u0004\u00081\u0010\u001d\"\u0004\u0008D\u0010\u001fR*\u0010H\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008F\u0010\u0012\u001a\u0004\u0008-\u0010\u001d\"\u0004\u0008G\u0010\u001fR*\u0010J\u001a\u0002082\u0006\u0010B\u001a\u0002088\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u0016\u001a\u0004\u0008!\u0010:\"\u0004\u0008I\u0010<R*\u0010N\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008K\u0010\u0012\u001a\u0004\u0008L\u0010\u001d\"\u0004\u0008M\u0010\u001fR*\u0010Q\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008(\u0010\u0012\u001a\u0004\u0008O\u0010\u001d\"\u0004\u0008P\u0010\u001fR*\u0010T\u001a\u0002082\u0006\u0010B\u001a\u0002088\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008R\u0010\u0016\u001a\u0004\u0008&\u0010:\"\u0004\u0008S\u0010<R\u001a\u0010Y\u001a\u00020U8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008O\u0010V\u001a\u0004\u0008W\u0010XR(\u0010^\u001a\u0004\u0018\u00010Z2\u0008\u0010B\u001a\u0004\u0018\u00010Z8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008L\u0010[\u001a\u0004\u0008\\\u0010]R\u0011\u0010b\u001a\u00020_8F\u00a2\u0006\u0006\u001a\u0004\u0008`\u0010aR\u0013\u0010d\u001a\u0004\u0018\u00010\r8F\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010cR\u0013\u0010e\u001a\u0004\u0018\u00010\r8F\u00a2\u0006\u0006\u001a\u0004\u0008F\u0010cR\u0014\u0010f\u001a\u0002088@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010:R\u0014\u0010h\u001a\u0002088@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010:R\u0014\u0010j\u001a\u00020\u001a8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008i\u0010\u001dR\u0014\u0010k\u001a\u00020\u001a8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008K\u0010\u001dR\u0014\u0010n\u001a\u00020l8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010mR\u0016\u0010o\u001a\u0004\u0018\u00010l8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008R\u0010m\u00a8\u0006p"
    }
    d2 = {
        "Landroidx/compose/ui/node/q0;",
        "",
        "Landroidx/compose/ui/node/l0;",
        "layoutNode",
        "<init>",
        "(Landroidx/compose/ui/node/l0;)V",
        "",
        "D",
        "()V",
        "G",
        "E",
        "F",
        "H",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "J",
        "(J)V",
        "a",
        "Z",
        "B",
        "K",
        "C",
        "I",
        "Landroidx/compose/ui/node/l0;",
        "l",
        "()Landroidx/compose/ui/node/l0;",
        "",
        "b",
        "g",
        "()Z",
        "P",
        "(Z)V",
        "detachedFromParentLookaheadPass",
        "c",
        "h",
        "Q",
        "detachedFromParentLookaheadPlacement",
        "Landroidx/compose/ui/node/l0$e;",
        "d",
        "Landroidx/compose/ui/node/l0$e;",
        "n",
        "()Landroidx/compose/ui/node/l0$e;",
        "R",
        "(Landroidx/compose/ui/node/l0$e;)V",
        "layoutState",
        "e",
        "t",
        "W",
        "lookaheadMeasurePending",
        "f",
        "r",
        "U",
        "lookaheadLayoutPending",
        "s",
        "V",
        "lookaheadLayoutPendingForAlignment",
        "",
        "x",
        "()I",
        "X",
        "(I)V",
        "nextChildLookaheadPlaceOrder",
        "i",
        "y",
        "Y",
        "nextChildPlaceOrder",
        "value",
        "j",
        "O",
        "coordinatesAccessedDuringPlacement",
        "k",
        "N",
        "coordinatesAccessedDuringModifierPlacement",
        "L",
        "childrenAccessingCoordinatesDuringPlacement",
        "m",
        "q",
        "T",
        "lookaheadCoordinatesAccessedDuringPlacement",
        "p",
        "S",
        "lookaheadCoordinatesAccessedDuringModifierPlacement",
        "o",
        "M",
        "childrenAccessingLookaheadCoordinatesDuringPlacement",
        "Landroidx/compose/ui/node/b1;",
        "Landroidx/compose/ui/node/b1;",
        "v",
        "()Landroidx/compose/ui/node/b1;",
        "measurePassDelegate",
        "Landroidx/compose/ui/node/x0;",
        "Landroidx/compose/ui/node/x0;",
        "u",
        "()Landroidx/compose/ui/node/x0;",
        "lookaheadPassDelegate",
        "Landroidx/compose/ui/node/m1;",
        "z",
        "()Landroidx/compose/ui/node/m1;",
        "outerCoordinator",
        "()Landroidx/compose/ui/unit/c;",
        "lastConstraints",
        "lastLookaheadConstraints",
        "height",
        "A",
        "width",
        "w",
        "measurePending",
        "layoutPending",
        "Landroidx/compose/ui/node/b;",
        "()Landroidx/compose/ui/node/b;",
        "alignmentLinesOwner",
        "lookaheadAlignmentLinesOwner",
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
        "SMAP\nLayoutNodeLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,498:1\n1#2:499\n*E\n"
    }
.end annotation


# static fields
.field public static final r:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/node/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Z

.field private c:Z

.field private d:Landroidx/compose/ui/node/l0$e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Z

.field private f:Z

.field private g:Z

.field private h:I

.field private i:I

.field private j:Z

.field private k:Z

.field private l:I

.field private m:Z

.field private n:Z

.field private o:I

.field private final p:Landroidx/compose/ui/node/b1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Landroidx/compose/ui/node/x0;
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

.method public constructor <init>(Landroidx/compose/ui/node/l0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/node/q0;->a:Landroidx/compose/ui/node/l0;

    .line 6
    sget-object p1, Landroidx/compose/ui/node/l0$e;->Idle:Landroidx/compose/ui/node/l0$e;

    .line 8
    iput-object p1, p0, Landroidx/compose/ui/node/q0;->d:Landroidx/compose/ui/node/l0$e;

    .line 10
    new-instance p1, Landroidx/compose/ui/node/b1;

    .line 12
    invoke-direct {p1, p0}, Landroidx/compose/ui/node/b1;-><init>(Landroidx/compose/ui/node/q0;)V

    .line 15
    iput-object p1, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 17
    return-void
.end method


# virtual methods
.method public final A()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final B()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->W3()V

    .line 6
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->q:Landroidx/compose/ui/node/x0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/node/x0;->C3()V

    .line 13
    :cond_0
    return-void
.end method

.method public final C()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/b1;->J4(Z)V

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->q:Landroidx/compose/ui/node/x0;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/x0;->C4(Z)V

    .line 14
    :cond_0
    return-void
.end method

.method public final D()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->b4()V

    .line 6
    return-void
.end method

.method public final E()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/node/q0;->f:Z

    .line 4
    iput-boolean v0, p0, Landroidx/compose/ui/node/q0;->g:Z

    .line 6
    return-void
.end method

.method public final F()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/node/q0;->e:Z

    .line 4
    return-void
.end method

.method public final G()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->e4()V

    .line 6
    return-void
.end method

.method public final H()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->a:Landroidx/compose/ui/node/l0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/compose/ui/node/l0$e;->LayingOut:Landroidx/compose/ui/node/l0$e;

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 12
    sget-object v1, Landroidx/compose/ui/node/l0$e;->LookaheadLayingOut:Landroidx/compose/ui/node/l0$e;

    .line 14
    if-ne v0, v1, :cond_2

    .line 16
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 18
    invoke-virtual {v1}, Landroidx/compose/ui/node/b1;->b3()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 24
    invoke-virtual {p0, v2}, Landroidx/compose/ui/node/q0;->O(Z)V

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {p0, v2}, Landroidx/compose/ui/node/q0;->N(Z)V

    .line 31
    :cond_2
    :goto_0
    sget-object v1, Landroidx/compose/ui/node/l0$e;->LookaheadLayingOut:Landroidx/compose/ui/node/l0$e;

    .line 33
    if-ne v0, v1, :cond_4

    .line 35
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->q:Landroidx/compose/ui/node/x0;

    .line 37
    if-eqz v0, :cond_3

    .line 39
    invoke-virtual {v0}, Landroidx/compose/ui/node/x0;->A2()Z

    .line 42
    move-result v0

    .line 43
    if-ne v0, v2, :cond_3

    .line 45
    invoke-virtual {p0, v2}, Landroidx/compose/ui/node/q0;->T(Z)V

    .line 48
    return-void

    .line 49
    :cond_3
    invoke-virtual {p0, v2}, Landroidx/compose/ui/node/q0;->S(Z)V

    .line 52
    :cond_4
    return-void
.end method

.method public final I()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/ui/node/q0;->q:Landroidx/compose/ui/node/x0;

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/compose/ui/node/q0;->f:Z

    .line 7
    iput-boolean v0, p0, Landroidx/compose/ui/node/q0;->e:Z

    .line 9
    return-void
.end method

.method public final J(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->q:Landroidx/compose/ui/node/x0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/x0;->r4(J)V

    .line 8
    :cond_0
    return-void
.end method

.method public final K()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->w()Landroidx/compose/ui/node/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/a;->t()V

    .line 10
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->q:Landroidx/compose/ui/node/x0;

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/node/x0;->w()Landroidx/compose/ui/node/a;

    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/node/a;->t()V

    .line 23
    :cond_0
    return-void
.end method

.method public final L(I)V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/q0;->l:I

    .line 3
    iput p1, p0, Landroidx/compose/ui/node/q0;->l:I

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez v0, :cond_0

    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    if-nez p1, :cond_1

    .line 14
    move v1, v2

    .line 15
    :cond_1
    if-eq v0, v1, :cond_4

    .line 17
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->a:Landroidx/compose/ui/node/l0;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_2

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 28
    move-result-object v0

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    const/4 v0, 0x0

    .line 31
    :goto_1
    if-eqz v0, :cond_4

    .line 33
    if-nez p1, :cond_3

    .line 35
    iget p1, v0, Landroidx/compose/ui/node/q0;->l:I

    .line 37
    add-int/lit8 p1, p1, -0x1

    .line 39
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/q0;->L(I)V

    .line 42
    return-void

    .line 43
    :cond_3
    iget p1, v0, Landroidx/compose/ui/node/q0;->l:I

    .line 45
    add-int/2addr p1, v2

    .line 46
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/q0;->L(I)V

    .line 49
    :cond_4
    return-void
.end method

.method public final M(I)V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/q0;->o:I

    .line 3
    iput p1, p0, Landroidx/compose/ui/node/q0;->o:I

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez v0, :cond_0

    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    if-nez p1, :cond_1

    .line 14
    move v1, v2

    .line 15
    :cond_1
    if-eq v0, v1, :cond_4

    .line 17
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->a:Landroidx/compose/ui/node/l0;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_2

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 28
    move-result-object v0

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    const/4 v0, 0x0

    .line 31
    :goto_1
    if-eqz v0, :cond_4

    .line 33
    if-nez p1, :cond_3

    .line 35
    iget p1, v0, Landroidx/compose/ui/node/q0;->o:I

    .line 37
    add-int/lit8 p1, p1, -0x1

    .line 39
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/q0;->M(I)V

    .line 42
    return-void

    .line 43
    :cond_3
    iget p1, v0, Landroidx/compose/ui/node/q0;->o:I

    .line 45
    add-int/2addr p1, v2

    .line 46
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/q0;->M(I)V

    .line 49
    :cond_4
    return-void
.end method

.method public final N(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->k:Z

    .line 3
    if-eq v0, p1, :cond_1

    .line 5
    iput-boolean p1, p0, Landroidx/compose/ui/node/q0;->k:Z

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->j:Z

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget p1, p0, Landroidx/compose/ui/node/q0;->l:I

    .line 15
    add-int/lit8 p1, p1, 0x1

    .line 17
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/q0;->L(I)V

    .line 20
    return-void

    .line 21
    :cond_0
    if-nez p1, :cond_1

    .line 23
    iget-boolean p1, p0, Landroidx/compose/ui/node/q0;->j:Z

    .line 25
    if-nez p1, :cond_1

    .line 27
    iget p1, p0, Landroidx/compose/ui/node/q0;->l:I

    .line 29
    add-int/lit8 p1, p1, -0x1

    .line 31
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/q0;->L(I)V

    .line 34
    :cond_1
    return-void
.end method

.method public final O(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->j:Z

    .line 3
    if-eq v0, p1, :cond_1

    .line 5
    iput-boolean p1, p0, Landroidx/compose/ui/node/q0;->j:Z

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->k:Z

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget p1, p0, Landroidx/compose/ui/node/q0;->l:I

    .line 15
    add-int/lit8 p1, p1, 0x1

    .line 17
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/q0;->L(I)V

    .line 20
    return-void

    .line 21
    :cond_0
    if-nez p1, :cond_1

    .line 23
    iget-boolean p1, p0, Landroidx/compose/ui/node/q0;->k:Z

    .line 25
    if-nez p1, :cond_1

    .line 27
    iget p1, p0, Landroidx/compose/ui/node/q0;->l:I

    .line 29
    add-int/lit8 p1, p1, -0x1

    .line 31
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/q0;->L(I)V

    .line 34
    :cond_1
    return-void
.end method

.method public final P(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/q0;->b:Z

    .line 3
    return-void
.end method

.method public final Q(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/q0;->c:Z

    .line 3
    return-void
.end method

.method public final R(Landroidx/compose/ui/node/l0$e;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/l0$e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/q0;->d:Landroidx/compose/ui/node/l0$e;

    .line 3
    return-void
.end method

.method public final S(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->n:Z

    .line 3
    if-eq v0, p1, :cond_1

    .line 5
    iput-boolean p1, p0, Landroidx/compose/ui/node/q0;->n:Z

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->m:Z

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget p1, p0, Landroidx/compose/ui/node/q0;->o:I

    .line 15
    add-int/lit8 p1, p1, 0x1

    .line 17
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/q0;->M(I)V

    .line 20
    return-void

    .line 21
    :cond_0
    if-nez p1, :cond_1

    .line 23
    iget-boolean p1, p0, Landroidx/compose/ui/node/q0;->m:Z

    .line 25
    if-nez p1, :cond_1

    .line 27
    iget p1, p0, Landroidx/compose/ui/node/q0;->o:I

    .line 29
    add-int/lit8 p1, p1, -0x1

    .line 31
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/q0;->M(I)V

    .line 34
    :cond_1
    return-void
.end method

.method public final T(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->m:Z

    .line 3
    if-eq v0, p1, :cond_1

    .line 5
    iput-boolean p1, p0, Landroidx/compose/ui/node/q0;->m:Z

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->n:Z

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget p1, p0, Landroidx/compose/ui/node/q0;->o:I

    .line 15
    add-int/lit8 p1, p1, 0x1

    .line 17
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/q0;->M(I)V

    .line 20
    return-void

    .line 21
    :cond_0
    if-nez p1, :cond_1

    .line 23
    iget-boolean p1, p0, Landroidx/compose/ui/node/q0;->n:Z

    .line 25
    if-nez p1, :cond_1

    .line 27
    iget p1, p0, Landroidx/compose/ui/node/q0;->o:I

    .line 29
    add-int/lit8 p1, p1, -0x1

    .line 31
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/q0;->M(I)V

    .line 34
    :cond_1
    return-void
.end method

.method public final U(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/q0;->f:Z

    .line 3
    return-void
.end method

.method public final V(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/q0;->g:Z

    .line 3
    return-void
.end method

.method public final W(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/q0;->e:Z

    .line 3
    return-void
.end method

.method public final X(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/node/q0;->h:I

    .line 3
    return-void
.end method

.method public final Y(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/node/q0;->i:I

    .line 3
    return-void
.end method

.method public final Z()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->k5()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->a:Landroidx/compose/ui/node/l0;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    const/4 v5, 0x7

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/node/l0;->Z1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 25
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->q:Landroidx/compose/ui/node/x0;

    .line 27
    if-eqz v0, :cond_2

    .line 29
    invoke-virtual {v0}, Landroidx/compose/ui/node/x0;->g5()Z

    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x1

    .line 34
    if-ne v0, v1, :cond_2

    .line 36
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->a:Landroidx/compose/ui/node/l0;

    .line 38
    invoke-static {v0}, Landroidx/compose/ui/node/r0;->a(Landroidx/compose/ui/node/l0;)Z

    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 44
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->a:Landroidx/compose/ui/node/l0;

    .line 46
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 49
    move-result-object v1

    .line 50
    if-eqz v1, :cond_2

    .line 52
    const/4 v5, 0x7

    .line 53
    const/4 v6, 0x0

    .line 54
    const/4 v2, 0x0

    .line 55
    const/4 v3, 0x0

    .line 56
    const/4 v4, 0x0

    .line 57
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/node/l0;->Z1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 60
    return-void

    .line 61
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->a:Landroidx/compose/ui/node/l0;

    .line 63
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 66
    move-result-object v1

    .line 67
    if-eqz v1, :cond_2

    .line 69
    const/4 v5, 0x7

    .line 70
    const/4 v6, 0x0

    .line 71
    const/4 v2, 0x0

    .line 72
    const/4 v3, 0x0

    .line 73
    const/4 v4, 0x0

    .line 74
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/node/l0;->V1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 77
    :cond_2
    return-void
.end method

.method public final a()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->q:Landroidx/compose/ui/node/x0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/node/x0;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/ui/node/x0;-><init>(Landroidx/compose/ui/node/q0;)V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/node/q0;->q:Landroidx/compose/ui/node/x0;

    .line 12
    :cond_0
    return-void
.end method

.method public final b()Landroidx/compose/ui/node/b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    return-object v0
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/q0;->l:I

    .line 3
    return v0
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/q0;->o:I

    .line 3
    return v0
.end method

.method public final e()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->k:Z

    .line 3
    return v0
.end method

.method public final f()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->j:Z

    .line 3
    return v0
.end method

.method public final g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->b:Z

    .line 3
    return v0
.end method

.method public final h()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->c:Z

    .line 3
    return v0
.end method

.method public final i()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final j()Landroidx/compose/ui/unit/c;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->F2()Landroidx/compose/ui/unit/c;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final k()Landroidx/compose/ui/unit/c;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->q:Landroidx/compose/ui/node/x0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/x0;->z2()Landroidx/compose/ui/unit/c;

    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public final l()Landroidx/compose/ui/node/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->a:Landroidx/compose/ui/node/l0;

    .line 3
    return-object v0
.end method

.method public final m()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->g3()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final n()Landroidx/compose/ui/node/l0$e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->d:Landroidx/compose/ui/node/l0$e;

    .line 3
    return-object v0
.end method

.method public final o()Landroidx/compose/ui/node/b;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->q:Landroidx/compose/ui/node/x0;

    .line 3
    return-object v0
.end method

.method public final p()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->n:Z

    .line 3
    return v0
.end method

.method public final q()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->m:Z

    .line 3
    return v0
.end method

.method public final r()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->f:Z

    .line 3
    return v0
.end method

.method public final s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->g:Z

    .line 3
    return v0
.end method

.method public final t()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/q0;->e:Z

    .line 3
    return v0
.end method

.method public final u()Landroidx/compose/ui/node/x0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->q:Landroidx/compose/ui/node/x0;

    .line 3
    return-object v0
.end method

.method public final v()Landroidx/compose/ui/node/b1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    return-object v0
.end method

.method public final w()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->p:Landroidx/compose/ui/node/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->n3()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final x()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/q0;->h:I

    .line 3
    return v0
.end method

.method public final y()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/q0;->i:I

    .line 3
    return v0
.end method

.method public final z()Landroidx/compose/ui/node/m1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/q0;->a:Landroidx/compose/ui/node/l0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/k1;->p()Landroidx/compose/ui/node/m1;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

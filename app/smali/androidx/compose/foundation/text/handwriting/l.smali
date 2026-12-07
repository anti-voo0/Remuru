.class public Landroidx/compose/foundation/text/handwriting/l;
.super Landroidx/compose/ui/node/m;
.source "StylusHandwriting.kt"

# interfaces
.implements Landroidx/compose/ui/node/f2;
.implements Landroidx/compose/ui/focus/m;
.implements Landroidx/compose/ui/focus/p0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0011\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0015\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0018\u0010\u0017R(\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\tR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0014\u0010)\u001a\u00020&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\'\u0010(\u00a8\u0006*"
    }
    d2 = {
        "Landroidx/compose/foundation/text/handwriting/l;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/f2;",
        "Landroidx/compose/ui/focus/m;",
        "Landroidx/compose/ui/focus/p0;",
        "Lkotlin/Function0;",
        "",
        "onHandwritingSlopExceeded",
        "<init>",
        "(Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/ui/focus/v0;",
        "focusState",
        "e0",
        "(Landroidx/compose/ui/focus/v0;)V",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "Landroidx/compose/ui/unit/v;",
        "bounds",
        "f7",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "s4",
        "()V",
        "L8",
        "s",
        "Lkotlin/jvm/functions/Function0;",
        "sc",
        "()Lkotlin/jvm/functions/Function0;",
        "tc",
        "",
        "t",
        "Z",
        "focused",
        "Landroidx/compose/ui/input/pointer/c1;",
        "u",
        "Landroidx/compose/ui/input/pointer/c1;",
        "suspendingPointerInputModifierNode",
        "Landroidx/compose/ui/node/p2;",
        "u3",
        "()J",
        "touchBoundsExpansion",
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


# static fields
.field public static final v:I = 0x8


# instance fields
.field private s:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Z

.field private final u:Landroidx/compose/ui/input/pointer/c1;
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

.method public constructor <init>(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/handwriting/l;->s:Lkotlin/jvm/functions/Function0;

    .line 6
    new-instance p1, Landroidx/compose/foundation/text/handwriting/l$a;

    .line 8
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/handwriting/l$a;-><init>(Landroidx/compose/foundation/text/handwriting/l;)V

    .line 11
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/a1;->a(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/input/pointer/c1;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 18
    check-cast p1, Landroidx/compose/ui/input/pointer/c1;

    .line 20
    iput-object p1, p0, Landroidx/compose/foundation/text/handwriting/l;->u:Landroidx/compose/ui/input/pointer/c1;

    .line 22
    return-void
.end method

.method public static final synthetic rc(Landroidx/compose/foundation/text/handwriting/l;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/foundation/text/handwriting/l;->t:Z

    .line 3
    return p0
.end method


# virtual methods
.method public final L8()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/handwriting/l;->u:Landroidx/compose/ui/input/pointer/c1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/c1;->L8()V

    .line 6
    return-void
.end method

.method public e0(Landroidx/compose/ui/focus/v0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/focus/v0;->a()Z

    .line 4
    move-result p1

    .line 5
    iput-boolean p1, p0, Landroidx/compose/foundation/text/handwriting/l;->t:Z

    .line 7
    return-void
.end method

.method public f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 1
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/handwriting/l;->u:Landroidx/compose/ui/input/pointer/c1;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/compose/ui/node/f2;->f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 6
    return-void
.end method

.method public s4()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/handwriting/l;->u:Landroidx/compose/ui/input/pointer/c1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/node/f2;->s4()V

    .line 6
    return-void
.end method

.method public final sc()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/handwriting/l;->s:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final tc(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/handwriting/l;->s:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public u3()J
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/text/handwriting/k;->a()Landroidx/compose/ui/node/s;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/s;->m(Landroidx/compose/ui/unit/e;)J

    .line 16
    move-result-wide v0

    .line 17
    return-wide v0
.end method

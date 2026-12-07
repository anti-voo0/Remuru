.class public final Landroidx/compose/foundation/draganddrop/b0$a$a;
.super Ljava/lang/Object;
.source "LegacyDragAndDropSource.android.kt"

# interfaces
.implements Landroidx/compose/foundation/draganddrop/r;
.implements Landroidx/compose/ui/input/pointer/n0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/draganddrop/b0$a;->invoke(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0081\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u000c*\u0001\u0000\u0008\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007JE\u0010\u000f\u001a\u00028\u0000\"\n\u0008\u0000\u0010\t*\u0004\u0018\u00010\u00082\'\u0010\u000e\u001a#\u0008\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u00080\n\u00a2\u0006\u0002\u0008\rH\u0096A\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0014\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0097\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0014\u0010\u0016\u001a\u00020\u0012*\u00020\u0015H\u0097\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0014\u0010\u0019\u001a\u00020\u0018*\u00020\u0011H\u0097\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u0018*\u00020\u0015H\u0097\u0001\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u0011*\u00020\u0018H\u0097\u0001\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u0011*\u00020\u0012H\u0097\u0001\u00a2\u0006\u0004\u0008\u001f\u0010\u0014J\u0014\u0010 \u001a\u00020\u0011*\u00020\u0015H\u0097\u0001\u00a2\u0006\u0004\u0008 \u0010\u0017J\u0014\u0010!\u001a\u00020\u0015*\u00020\u0018H\u0097\u0001\u00a2\u0006\u0004\u0008!\u0010\"J\u0014\u0010#\u001a\u00020\u0015*\u00020\u0012H\u0097\u0001\u00a2\u0006\u0004\u0008#\u0010$J\u0014\u0010%\u001a\u00020\u0015*\u00020\u0011H\u0097\u0001\u00a2\u0006\u0004\u0008%\u0010$J\u0014\u0010(\u001a\u00020\'*\u00020&H\u0097\u0001\u00a2\u0006\u0004\u0008(\u0010)J\u0014\u0010,\u001a\u00020+*\u00020*H\u0097\u0001\u00a2\u0006\u0004\u0008,\u0010-J\u0014\u0010.\u001a\u00020**\u00020+H\u0097\u0001\u00a2\u0006\u0004\u0008.\u0010-R\u0014\u00102\u001a\u00020/8\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u00080\u00101R\u0014\u00104\u001a\u00020+8VX\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u00083\u00101R\u0014\u00108\u001a\u0002058\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u00086\u00107R$\u0010?\u001a\u0002092\u0006\u0010:\u001a\u0002098V@VX\u0096\u000f\u00a2\u0006\u000c\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010>R\u0014\u0010B\u001a\u00020\u00128\u0016X\u0097\u0005\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010AR\u0014\u0010D\u001a\u00020\u00128\u0016X\u0097\u0005\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010A\u00a8\u0006E"
    }
    d2 = {
        "androidx/compose/foundation/draganddrop/b0$a$a",
        "Landroidx/compose/foundation/draganddrop/r;",
        "Landroidx/compose/ui/input/pointer/n0;",
        "Landroidx/compose/ui/draganddrop/l;",
        "transferData",
        "",
        "kb",
        "(Landroidx/compose/ui/draganddrop/l;)V",
        "",
        "R",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/input/pointer/c;",
        "Lkotlin/coroutines/Continuation;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "T6",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/unit/i;",
        "",
        "va",
        "(F)F",
        "Landroidx/compose/ui/unit/a0;",
        "s8",
        "(J)F",
        "",
        "f8",
        "(F)I",
        "Ha",
        "(J)I",
        "I4",
        "(I)F",
        "K4",
        "H",
        "F1",
        "(I)J",
        "I1",
        "(F)J",
        "i0",
        "Landroidx/compose/ui/unit/l;",
        "Lo0/j;",
        "U4",
        "(Landroidx/compose/ui/unit/l;)Lo0/j;",
        "Landroidx/compose/ui/unit/m;",
        "Lo0/n;",
        "E5",
        "(J)J",
        "O0",
        "Landroidx/compose/ui/unit/v;",
        "b",
        "()J",
        "size",
        "n0",
        "extendedTouchPadding",
        "Landroidx/compose/ui/platform/l5;",
        "c",
        "()Landroidx/compose/ui/platform/l5;",
        "viewConfiguration",
        "",
        "_",
        "xa",
        "()Z",
        "D8",
        "(Z)V",
        "interceptOutOfBoundsChildEvents",
        "a",
        "()F",
        "density",
        "s0",
        "fontScale",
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


# instance fields
.field private final synthetic a:Landroidx/compose/ui/input/pointer/n0;

.field final synthetic b:Landroidx/compose/ui/draganddrop/e;

.field final synthetic c:Landroidx/compose/foundation/draganddrop/b0;


# direct methods
.method constructor <init>(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/ui/draganddrop/e;Landroidx/compose/foundation/draganddrop/b0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->b:Landroidx/compose/ui/draganddrop/e;

    .line 3
    iput-object p3, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->c:Landroidx/compose/foundation/draganddrop/b0;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 10
    return-void
.end method


# virtual methods
.method public D8(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/input/pointer/n0;->D8(Z)V

    .line 6
    return-void
.end method

.method public E5(J)J
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->E5(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public F1(I)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->F1(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public H(J)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public Ha(J)I
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->Ha(J)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public I1(F)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->I1(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public I4(I)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public K4(F)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->K4(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public O0(J)J
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->O0(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public T6(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/input/pointer/c;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/input/pointer/n0;->T6(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public U4(Landroidx/compose/ui/unit/l;)Lo0/j;
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->U4(Landroidx/compose/ui/unit/l;)Lo0/j;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/n0;->b()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public c()Landroidx/compose/ui/platform/l5;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/n0;->c()Landroidx/compose/ui/platform/l5;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f8(F)I
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public i0(F)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/o;->i0(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public kb(Landroidx/compose/ui/draganddrop/l;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->b:Landroidx/compose/ui/draganddrop/e;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 5
    invoke-interface {v1}, Landroidx/compose/ui/input/pointer/n0;->b()J

    .line 8
    move-result-wide v1

    .line 9
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 12
    move-result-wide v1

    .line 13
    iget-object v3, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->c:Landroidx/compose/foundation/draganddrop/b0;

    .line 15
    invoke-virtual {v3}, Landroidx/compose/foundation/draganddrop/b0;->sc()Lkotlin/jvm/functions/Function1;

    .line 18
    move-result-object v3

    .line 19
    invoke-interface {v0, p1, v1, v2, v3}, Landroidx/compose/ui/draganddrop/e;->j9(Landroidx/compose/ui/draganddrop/l;JLkotlin/jvm/functions/Function1;)V

    .line 22
    return-void
.end method

.method public n0()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/n0;->n0()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public s8(J)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->s8(J)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public va(F)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public xa()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/b0$a$a;->a:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/n0;->xa()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

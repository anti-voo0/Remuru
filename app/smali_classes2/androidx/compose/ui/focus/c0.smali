.class public interface abstract Landroidx/compose/ui/focus/c0;
.super Ljava/lang/Object;
.source "FocusProperties.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/focus/c0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008f\u0018\u0000 A2\u00020\u0001:\u0001ARB\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028V@WX\u0097\u000e\u00a2\u0006\u0012\u0012\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u0006\u0010\u0007\"\u0004\u0008\u0008\u0010\tRB\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028V@WX\u0097\u000e\u00a2\u0006\u0012\u0012\u0004\u0008\u000f\u0010\u000b\u001a\u0004\u0008\r\u0010\u0007\"\u0004\u0008\u000e\u0010\tR\u001c\u0010\u0016\u001a\u00020\u00118&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015R$\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001bR$\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001d\u0010\u0019\"\u0004\u0008\u001e\u0010\u001bR$\u0010\"\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008 \u0010\u0019\"\u0004\u0008!\u0010\u001bR$\u0010%\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008#\u0010\u0019\"\u0004\u0008$\u0010\u001bR$\u0010(\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008&\u0010\u0019\"\u0004\u0008\'\u0010\u001bR$\u0010+\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008)\u0010\u0019\"\u0004\u0008*\u0010\u001bR$\u0010.\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008,\u0010\u0019\"\u0004\u0008-\u0010\u001bR$\u00101\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008/\u0010\u0019\"\u0004\u00080\u0010\u001bRF\u00107\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u0002\u00a2\u0006\u0002\u000842\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u0002\u00a2\u0006\u0002\u000848V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u00085\u0010\u0007\"\u0004\u00086\u0010\tRF\u0010:\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u0002\u00a2\u0006\u0002\u000842\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u0002\u00a2\u0006\u0002\u000848V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u00088\u0010\u0007\"\u0004\u00089\u0010\tR$\u0010@\u001a\u00020;2\u0006\u0010\u0017\u001a\u00020;8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006B\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/focus/c0;",
        "",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/focus/h;",
        "Landroidx/compose/ui/focus/k0;",
        "value",
        "U",
        "()Lkotlin/jvm/functions/Function1;",
        "e0",
        "(Lkotlin/jvm/functions/Function1;)V",
        "R",
        "()V",
        "enter",
        "J",
        "T",
        "d0",
        "exit",
        "",
        "Z",
        "()Z",
        "M",
        "(Z)V",
        "canFocus",
        "_",
        "F",
        "()Landroidx/compose/ui/focus/k0;",
        "f0",
        "(Landroidx/compose/ui/focus/k0;)V",
        "next",
        "Q",
        "S",
        "previous",
        "I",
        "K",
        "up",
        "L",
        "N",
        "down",
        "H",
        "W",
        "left",
        "G",
        "Y",
        "right",
        "B",
        "P",
        "start",
        "E",
        "V",
        "end",
        "Landroidx/compose/ui/focus/i;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "a0",
        "X",
        "onEnter",
        "b0",
        "c0",
        "onExit",
        "Lo0/j;",
        "h",
        "()Lo0/j;",
        "O",
        "(Lo0/j;)V",
        "focusRect",
        "a",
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


# static fields
.field public static final a:Landroidx/compose/ui/focus/c0$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/c0$a;->a:Landroidx/compose/ui/focus/c0$a;

    .line 3
    sput-object v0, Landroidx/compose/ui/focus/c0;->a:Landroidx/compose/ui/focus/c0$a;

    .line 5
    return-void
.end method

.method public static synthetic R()V
    .locals 0
    .annotation build Landroidx/compose/ui/q;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic d0()V
    .locals 0
    .annotation build Landroidx/compose/ui/q;
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public B()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/k0;->b()Landroidx/compose/ui/focus/k0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public E()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/k0;->b()Landroidx/compose/ui/focus/k0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public F()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/k0;->b()Landroidx/compose/ui/focus/k0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public G()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/k0;->b()Landroidx/compose/ui/focus/k0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public H()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/k0;->b()Landroidx/compose/ui/focus/k0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public I()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/k0;->b()Landroidx/compose/ui/focus/k0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public J()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/focus/h;",
            "Landroidx/compose/ui/focus/k0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/c0$c;->b:Landroidx/compose/ui/focus/c0$c;

    .line 3
    return-object v0
.end method

.method public K(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public L()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/k0;->b()Landroidx/compose/ui/focus/k0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public abstract M(Z)V
.end method

.method public N(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public O(Lo0/j;)V
    .locals 0
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public P(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public Q()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/k0;->b()Landroidx/compose/ui/focus/k0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public S(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public T(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/h;",
            "Landroidx/compose/ui/focus/k0;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Use onExit instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "onExit"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/focus/f0$b;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/ui/focus/f0$b;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/ui/focus/c0;->c0(Lkotlin/jvm/functions/Function1;)V

    .line 9
    return-void
.end method

.method public U()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/focus/h;",
            "Landroidx/compose/ui/focus/k0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/c0$b;->b:Landroidx/compose/ui/focus/c0$b;

    .line 3
    return-object v0
.end method

.method public V(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public W(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public X(Lkotlin/jvm/functions/Function1;)V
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
            "Landroidx/compose/ui/focus/i;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public Y(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public abstract Z()Z
.end method

.method public a0()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/focus/i;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/c0$d;->b:Landroidx/compose/ui/focus/c0$d;

    .line 3
    return-object v0
.end method

.method public b0()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/focus/i;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/c0$e;->b:Landroidx/compose/ui/focus/c0$e;

    .line 3
    return-object v0
.end method

.method public c0(Lkotlin/jvm/functions/Function1;)V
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
            "Landroidx/compose/ui/focus/i;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public e0(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/h;",
            "Landroidx/compose/ui/focus/k0;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Use onEnter instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "onEnter"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/focus/f0$b;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/ui/focus/f0$b;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/ui/focus/c0;->X(Lkotlin/jvm/functions/Function1;)V

    .line 9
    return-void
.end method

.method public f0(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public h()Lo0/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/c0;->a:Landroidx/compose/ui/focus/c0$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/focus/c0$a;->a()Lo0/j;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

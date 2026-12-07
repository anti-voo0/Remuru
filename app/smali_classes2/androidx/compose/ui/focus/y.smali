.class public interface abstract Landroidx/compose/ui/focus/y;
.super Ljava/lang/Object;
.source "FocusOwner.kt"

# interfaces
.implements Landroidx/compose/ui/focus/s;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008`\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J7\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0010\t\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\nH&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008\u001e\u0010\u0016J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008#\u0010\"J\'\u0010(\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\u000e\u0008\u0002\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u00060&H&\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H&\u00a2\u0006\u0004\u0008*\u0010+J\'\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u000e\u0008\u0002\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u00060&H&\u00a2\u0006\u0004\u0008.\u0010/J\u0017\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u000200H&\u00a2\u0006\u0004\u00081\u00102J\u000f\u00103\u001a\u00020\u0014H&\u00a2\u0006\u0004\u00083\u0010\u0016J\u000f\u00104\u001a\u00020\u0014H&\u00a2\u0006\u0004\u00084\u0010\u0016J\u0017\u00106\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u000bH&\u00a2\u0006\u0004\u00086\u00107J\u0017\u00109\u001a\u00020\u00142\u0006\u00105\u001a\u000208H&\u00a2\u0006\u0004\u00089\u0010:J\u000f\u0010;\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008;\u0010\u0016R\u0014\u0010?\u001a\u00020<8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008=\u0010>R\u001a\u0010D\u001a\u0008\u0012\u0004\u0012\u00020A0@8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008B\u0010CR\u0014\u0010H\u001a\u00020E8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008F\u0010GR\u001e\u0010L\u001a\u0004\u0018\u00010\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008I\u0010J\"\u0004\u0008K\u00107R\u001c\u0010P\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008M\u0010\"\"\u0004\u0008N\u0010O\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006Q\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/focus/y;",
        "Landroidx/compose/ui/focus/s;",
        "Landroidx/compose/ui/focus/h;",
        "focusDirection",
        "Lo0/j;",
        "previouslyFocusedRect",
        "",
        "d",
        "(Landroidx/compose/ui/focus/h;Lo0/j;)Z",
        "focusedRect",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/focus/z0;",
        "onFound",
        "F",
        "(ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;",
        "wrapAroundForOneDimensionalFocus",
        "x",
        "(IZ)Z",
        "D",
        "(ILo0/j;)Z",
        "",
        "E",
        "()V",
        "force",
        "refreshFocusEvents",
        "clearOwnerFocus",
        "s",
        "(ZZZI)Z",
        "u",
        "(I)Z",
        "g",
        "h",
        "()Lo0/j;",
        "t",
        "()Z",
        "A",
        "Landroidx/compose/ui/input/key/c;",
        "keyEvent",
        "Lkotlin/Function0;",
        "onFocusedItem",
        "z",
        "(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z",
        "l",
        "(Landroid/view/KeyEvent;)Z",
        "Landroidx/compose/ui/input/rotary/e;",
        "event",
        "p",
        "(Landroidx/compose/ui/input/rotary/e;Lkotlin/jvm/functions/Function0;)Z",
        "Ls0/c;",
        "C",
        "(Ls0/c;)Z",
        "q",
        "f",
        "node",
        "y",
        "(Landroidx/compose/ui/focus/z0;)V",
        "Landroidx/compose/ui/focus/m;",
        "w",
        "(Landroidx/compose/ui/focus/m;)V",
        "o",
        "Landroidx/compose/ui/g0;",
        "b",
        "()Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/collection/n2;",
        "Landroidx/compose/ui/focus/r;",
        "i",
        "()Landroidx/collection/n2;",
        "listeners",
        "Landroidx/compose/ui/focus/v0;",
        "B",
        "()Landroidx/compose/ui/focus/v0;",
        "rootState",
        "m",
        "()Landroidx/compose/ui/focus/z0;",
        "v",
        "activeFocusTargetNode",
        "r",
        "j",
        "(Z)V",
        "isFocusCaptured",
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


# direct methods
.method public static synthetic k(Landroidx/compose/ui/focus/y;Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    sget-object p2, Landroidx/compose/ui/focus/y$a;->b:Landroidx/compose/ui/focus/y$a;

    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/ui/focus/y;->z(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z

    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: dispatchKeyEvent-YhN2O0w"

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0
.end method

.method public static synthetic n(Landroidx/compose/ui/focus/y;Landroidx/compose/ui/input/rotary/e;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    sget-object p2, Landroidx/compose/ui/focus/y$b;->b:Landroidx/compose/ui/focus/y$b;

    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/ui/focus/y;->p(Landroidx/compose/ui/input/rotary/e;Lkotlin/jvm/functions/Function0;)Z

    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: dispatchRotaryEvent"

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0
.end method


# virtual methods
.method public abstract A()Z
.end method

.method public abstract B()Landroidx/compose/ui/focus/v0;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract C(Ls0/c;)Z
    .param p1    # Ls0/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract D(ILo0/j;)Z
    .param p2    # Lo0/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract E()V
.end method

.method public abstract F(ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;
    .param p2    # Lo0/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lo0/j;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/z0;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract b()Landroidx/compose/ui/g0;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract d(Landroidx/compose/ui/focus/h;Lo0/j;)Z
    .param p1    # Landroidx/compose/ui/focus/h;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lo0/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract f()V
.end method

.method public abstract g()V
.end method

.method public abstract h()Lo0/j;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract i()Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/n2<",
            "Landroidx/compose/ui/focus/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract j(Z)V
.end method

.method public abstract l(Landroid/view/KeyEvent;)Z
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract m()Landroidx/compose/ui/focus/z0;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract o()V
.end method

.method public abstract p(Landroidx/compose/ui/input/rotary/e;Lkotlin/jvm/functions/Function0;)Z
    .param p1    # Landroidx/compose/ui/input/rotary/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/rotary/e;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation
.end method

.method public abstract q()V
.end method

.method public abstract r()Z
.end method

.method public abstract s(ZZZI)Z
.end method

.method public abstract t()Z
.end method

.method public abstract u(I)Z
.end method

.method public abstract v(Landroidx/compose/ui/focus/z0;)V
    .param p1    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract w(Landroidx/compose/ui/focus/m;)V
    .param p1    # Landroidx/compose/ui/focus/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract x(IZ)Z
.end method

.method public abstract y(Landroidx/compose/ui/focus/z0;)V
    .param p1    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract z(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/KeyEvent;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation
.end method

.class public abstract Landroidx/navigationevent/o;
.super Landroidx/navigationevent/h;
.source "OnBackInvokedInput.android.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x21
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u00002\u00020\u0001B\u0019\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\u0082\u0001\u0002\u001e\u001f\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/navigationevent/o;",
        "Landroidx/navigationevent/h;",
        "Landroid/window/OnBackInvokedDispatcher;",
        "onBackInvokedDispatcher",
        "",
        "onBackInvokedCallbackPriority",
        "<init>",
        "(Landroid/window/OnBackInvokedDispatcher;I)V",
        "",
        "shouldBeRegistered",
        "",
        "v",
        "(Z)V",
        "Landroid/window/OnBackInvokedCallback;",
        "t",
        "()Landroid/window/OnBackInvokedCallback;",
        "q",
        "()V",
        "hasEnabledHandlers",
        "o",
        "d",
        "Landroid/window/OnBackInvokedDispatcher;",
        "e",
        "I",
        "f",
        "Landroid/window/OnBackInvokedCallback;",
        "onBackInvokedCallback",
        "g",
        "Z",
        "backInvokedCallbackRegistered",
        "Landroidx/navigationevent/m;",
        "Landroidx/navigationevent/p;",
        "navigationevent"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final d:Landroid/window/OnBackInvokedDispatcher;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:I

.field private final f:Landroid/window/OnBackInvokedCallback;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Z


# direct methods
.method private constructor <init>(Landroid/window/OnBackInvokedDispatcher;I)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/navigationevent/h;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/navigationevent/o;->d:Landroid/window/OnBackInvokedDispatcher;

    .line 4
    iput p2, p0, Landroidx/navigationevent/o;->e:I

    .line 5
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x21

    if-ne p1, p2, :cond_0

    .line 6
    new-instance p1, Landroidx/navigationevent/n;

    invoke-direct {p1, p0}, Landroidx/navigationevent/n;-><init>(Landroidx/navigationevent/o;)V

    goto :goto_0

    .line 7
    :cond_0
    invoke-direct {p0}, Landroidx/navigationevent/o;->t()Landroid/window/OnBackInvokedCallback;

    move-result-object p1

    .line 8
    :goto_0
    iput-object p1, p0, Landroidx/navigationevent/o;->f:Landroid/window/OnBackInvokedCallback;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/window/OnBackInvokedDispatcher;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/navigationevent/o;-><init>(Landroid/window/OnBackInvokedDispatcher;I)V

    return-void
.end method

.method public static s(Landroidx/navigationevent/o;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/navigationevent/h;->b()V

    .line 4
    return-void
.end method

.method private final t()Landroid/window/OnBackInvokedCallback;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x22
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigationevent/o$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/navigationevent/o$a;-><init>(Landroidx/navigationevent/o;)V

    .line 6
    invoke-static {v0}, Landroidx/appcompat/app/i;->a(Ljava/lang/Object;)Landroid/window/OnBackInvokedCallback;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method private static final u(Landroidx/navigationevent/o;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/navigationevent/h;->b()V

    .line 4
    return-void
.end method

.method private final v(Z)V
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-boolean v0, p0, Landroidx/navigationevent/o;->g:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object p1, p0, Landroidx/navigationevent/o;->d:Landroid/window/OnBackInvokedDispatcher;

    .line 9
    iget v0, p0, Landroidx/navigationevent/o;->e:I

    .line 11
    iget-object v1, p0, Landroidx/navigationevent/o;->f:Landroid/window/OnBackInvokedCallback;

    .line 13
    invoke-static {p1, v0, v1}, Landroidx/appcompat/app/m;->a(Landroid/window/OnBackInvokedDispatcher;ILandroid/window/OnBackInvokedCallback;)V

    .line 16
    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, Landroidx/navigationevent/o;->g:Z

    .line 19
    return-void

    .line 20
    :cond_0
    if-nez p1, :cond_1

    .line 22
    iget-boolean p1, p0, Landroidx/navigationevent/o;->g:Z

    .line 24
    if-eqz p1, :cond_1

    .line 26
    iget-object p1, p0, Landroidx/navigationevent/o;->d:Landroid/window/OnBackInvokedDispatcher;

    .line 28
    iget-object v0, p0, Landroidx/navigationevent/o;->f:Landroid/window/OnBackInvokedCallback;

    .line 30
    invoke-static {p1, v0}, Landroidx/appcompat/app/k;->a(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 33
    const/4 p1, 0x0

    .line 34
    iput-boolean p1, p0, Landroidx/navigationevent/o;->g:Z

    .line 36
    :cond_1
    return-void
.end method


# virtual methods
.method protected o(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/navigationevent/o;->v(Z)V

    .line 4
    return-void
.end method

.method protected q()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/navigationevent/o;->v(Z)V

    .line 5
    return-void
.end method

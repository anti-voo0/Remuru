.class public final Landroidx/compose/ui/focus/u0;
.super Landroidx/compose/ui/g0$d;
.source "FocusRestorer.kt"

# interfaces
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/ui/focus/g0;
.implements Landroidx/compose/ui/focus/p0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0008R+\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b0\u0013\u00a2\u0006\u0002\u0008\u00158\u0002X\u0082\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u0012\u0004\u0008\u0018\u0010\u0019R%\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b0\u0013\u00a2\u0006\u0002\u0008\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u0017\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/ui/focus/u0;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/ui/focus/g0;",
        "Landroidx/compose/ui/focus/p0;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/focus/k0;",
        "fallback",
        "<init>",
        "(Landroidx/compose/ui/focus/k0;)V",
        "Landroidx/compose/ui/focus/c0;",
        "focusProperties",
        "",
        "u9",
        "(Landroidx/compose/ui/focus/c0;)V",
        "p",
        "Landroidx/compose/ui/focus/k0;",
        "gc",
        "()Landroidx/compose/ui/focus/k0;",
        "ic",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/focus/i;",
        "Lkotlin/ExtensionFunctionType;",
        "q",
        "Lkotlin/jvm/functions/Function1;",
        "hc",
        "()V",
        "onExit",
        "r",
        "onEnter",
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
.field public static final s:I = 0x8


# instance fields
.field private p:Landroidx/compose/ui/focus/k0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/focus/i;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/focus/i;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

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

.method public constructor <init>(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/focus/u0;->p:Landroidx/compose/ui/focus/k0;

    .line 6
    new-instance p1, Landroidx/compose/ui/focus/u0$b;

    .line 8
    invoke-direct {p1, p0}, Landroidx/compose/ui/focus/u0$b;-><init>(Landroidx/compose/ui/focus/u0;)V

    .line 11
    iput-object p1, p0, Landroidx/compose/ui/focus/u0;->q:Lkotlin/jvm/functions/Function1;

    .line 13
    new-instance p1, Landroidx/compose/ui/focus/u0$a;

    .line 15
    invoke-direct {p1, p0}, Landroidx/compose/ui/focus/u0$a;-><init>(Landroidx/compose/ui/focus/u0;)V

    .line 18
    iput-object p1, p0, Landroidx/compose/ui/focus/u0;->r:Lkotlin/jvm/functions/Function1;

    .line 20
    return-void
.end method

.method private static synthetic hc()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final gc()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/u0;->p:Landroidx/compose/ui/focus/k0;

    .line 3
    return-object v0
.end method

.method public final ic(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/focus/u0;->p:Landroidx/compose/ui/focus/k0;

    .line 3
    return-void
.end method

.method public u9(Landroidx/compose/ui/focus/c0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/focus/c0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/u0;->r:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/c0;->X(Lkotlin/jvm/functions/Function1;)V

    .line 6
    iget-object v0, p0, Landroidx/compose/ui/focus/u0;->q:Lkotlin/jvm/functions/Function1;

    .line 8
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/c0;->c0(Lkotlin/jvm/functions/Function1;)V

    .line 11
    return-void
.end method

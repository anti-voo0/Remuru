.class public abstract Landroidx/compose/ui/text/font/k;
.super Landroidx/compose/ui/text/font/d;
.source "AndroidPreloadedFont.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00081\u0018\u00002\u00020\u0001B!\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001b\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\nH \u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0019R$\u0010\u001f\u001a\u0004\u0018\u00010\u000c8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u0014\u0010\u001d\"\u0004\u0008\u001b\u0010\u001eR\u0016\u0010\"\u001a\u0004\u0018\u00010 8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010!\u0082\u0001\u0003#$%\u00a8\u0006&"
    }
    d2 = {
        "Landroidx/compose/ui/text/font/k;",
        "Landroidx/compose/ui/text/font/d;",
        "Landroidx/compose/ui/text/font/v0;",
        "weight",
        "Landroidx/compose/ui/text/font/q0;",
        "style",
        "Landroidx/compose/ui/text/font/u0$e;",
        "variationSettings",
        "<init>",
        "(Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;)V",
        "Landroid/content/Context;",
        "context",
        "Landroid/graphics/Typeface;",
        "f",
        "(Landroid/content/Context;)Landroid/graphics/Typeface;",
        "i",
        "g",
        "Landroidx/compose/ui/text/font/v0;",
        "b",
        "()Landroidx/compose/ui/text/font/v0;",
        "h",
        "I",
        "d",
        "()I",
        "",
        "Z",
        "didInitWithContext",
        "j",
        "Landroid/graphics/Typeface;",
        "()Landroid/graphics/Typeface;",
        "(Landroid/graphics/Typeface;)V",
        "typeface",
        "",
        "()Ljava/lang/String;",
        "cacheKey",
        "Landroidx/compose/ui/text/font/a;",
        "Landroidx/compose/ui/text/font/b;",
        "Landroidx/compose/ui/text/font/c;",
        "ui-text"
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
.field public static final k:I


# instance fields
.field private final g:Landroidx/compose/ui/text/font/v0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:I

.field private i:Z

.field private j:Landroid/graphics/Typeface;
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

.method private constructor <init>(Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;)V
    .locals 3

    .prologue
    .line 2
    sget-object v0, Landroidx/compose/ui/text/font/o0;->b:Landroidx/compose/ui/text/font/o0$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-static {}, Landroidx/compose/ui/text/font/o0;->b()I

    move-result v0

    .line 4
    sget-object v1, Landroidx/compose/ui/text/font/l;->a:Landroidx/compose/ui/text/font/l;

    const/4 v2, 0x0

    .line 5
    invoke-direct {p0, v0, v1, p3, v2}, Landroidx/compose/ui/text/font/d;-><init>(ILandroidx/compose/ui/text/font/d$a;Landroidx/compose/ui/text/font/u0$e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 6
    iput-object p1, p0, Landroidx/compose/ui/text/font/k;->g:Landroidx/compose/ui/text/font/v0;

    .line 7
    iput p2, p0, Landroidx/compose/ui/text/font/k;->h:I

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/text/font/k;-><init>(Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;)V

    return-void
.end method


# virtual methods
.method public final b()Landroidx/compose/ui/text/font/v0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/font/k;->g:Landroidx/compose/ui/text/font/v0;

    .line 3
    return-object v0
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/font/k;->h:I

    .line 3
    return v0
.end method

.method public abstract f(Landroid/content/Context;)Landroid/graphics/Typeface;
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract g()Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public final h()Landroid/graphics/Typeface;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/font/k;->j:Landroid/graphics/Typeface;

    .line 3
    return-object v0
.end method

.method public final i(Landroid/content/Context;)Landroid/graphics/Typeface;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/font/k;->i:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/text/font/k;->j:Landroid/graphics/Typeface;

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/font/k;->f(Landroid/content/Context;)Landroid/graphics/Typeface;

    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Landroidx/compose/ui/text/font/k;->j:Landroid/graphics/Typeface;

    .line 15
    :cond_0
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Landroidx/compose/ui/text/font/k;->i:Z

    .line 18
    iget-object p1, p0, Landroidx/compose/ui/text/font/k;->j:Landroid/graphics/Typeface;

    .line 20
    return-object p1
.end method

.method public final j(Landroid/graphics/Typeface;)V
    .locals 0
    .param p1    # Landroid/graphics/Typeface;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/text/font/k;->j:Landroid/graphics/Typeface;

    .line 3
    return-void
.end method

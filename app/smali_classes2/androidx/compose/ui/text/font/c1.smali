.class public final Landroidx/compose/ui/text/font/c1;
.super Ljava/lang/Object;
.source "PlatformFontFamilyTypefaceAdapter.android.kt"

# interfaces
.implements Landroidx/compose/ui/text/font/i0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JI\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00082\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000c0\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/compose/ui/text/font/c1;",
        "Landroidx/compose/ui/text/font/i0;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/text/font/s1;",
        "typefaceRequest",
        "Landroidx/compose/ui/text/font/d1;",
        "platformFontLoader",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/text/font/v1$b;",
        "",
        "onAsyncCompletion",
        "",
        "createDefaultTypeface",
        "Landroidx/compose/ui/text/font/v1;",
        "a",
        "(Landroidx/compose/ui/text/font/s1;Landroidx/compose/ui/text/font/d1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/font/v1;",
        "Landroidx/compose/ui/text/font/h1;",
        "Landroidx/compose/ui/text/font/h1;",
        "platformTypefaceResolver",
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
.field public static final b:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/text/font/h1;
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

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Landroidx/compose/ui/text/font/l1;->a()Landroidx/compose/ui/text/font/h1;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/compose/ui/text/font/c1;->a:Landroidx/compose/ui/text/font/h1;

    .line 10
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/text/font/s1;Landroidx/compose/ui/text/font/d1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/font/v1;
    .locals 1
    .param p1    # Landroidx/compose/ui/text/font/s1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/font/d1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/font/s1;",
            "Landroidx/compose/ui/text/font/d1;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/font/v1$b;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/font/s1;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Landroidx/compose/ui/text/font/v1;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->h()Landroidx/compose/ui/text/font/y;

    .line 4
    move-result-object p2

    .line 5
    const/4 p3, 0x0

    .line 6
    if-eqz p2, :cond_3

    .line 8
    instance-of p4, p2, Landroidx/compose/ui/text/font/p;

    .line 10
    if-eqz p4, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    instance-of p4, p2, Landroidx/compose/ui/text/font/z0;

    .line 15
    if-eqz p4, :cond_1

    .line 17
    iget-object p2, p0, Landroidx/compose/ui/text/font/c1;->a:Landroidx/compose/ui/text/font/h1;

    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->h()Landroidx/compose/ui/text/font/y;

    .line 22
    move-result-object p4

    .line 23
    check-cast p4, Landroidx/compose/ui/text/font/z0;

    .line 25
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->k()Landroidx/compose/ui/text/font/v0;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->i()I

    .line 32
    move-result p1

    .line 33
    invoke-interface {p2, p4, v0, p1}, Landroidx/compose/ui/text/font/h1;->a(Landroidx/compose/ui/text/font/z0;Landroidx/compose/ui/text/font/v0;I)Landroid/graphics/Typeface;

    .line 36
    move-result-object p1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    instance-of p2, p2, Landroidx/compose/ui/text/font/a1;

    .line 40
    if-eqz p2, :cond_2

    .line 42
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->h()Landroidx/compose/ui/text/font/y;

    .line 45
    move-result-object p2

    .line 46
    check-cast p2, Landroidx/compose/ui/text/font/a1;

    .line 48
    invoke-virtual {p2}, Landroidx/compose/ui/text/font/a1;->n()Landroidx/compose/ui/text/font/o1;

    .line 51
    move-result-object p2

    .line 52
    const-string p4, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidTypeface"

    .line 54
    invoke-static {p2, p4}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    check-cast p2, Landroidx/compose/ui/text/platform/q;

    .line 59
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->k()Landroidx/compose/ui/text/font/v0;

    .line 62
    move-result-object p4

    .line 63
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->i()I

    .line 66
    move-result v0

    .line 67
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->j()I

    .line 70
    move-result p1

    .line 71
    invoke-interface {p2, p4, v0, p1}, Landroidx/compose/ui/text/platform/q;->b(Landroidx/compose/ui/text/font/v0;II)Landroid/graphics/Typeface;

    .line 74
    move-result-object p1

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    return-object p3

    .line 77
    :cond_3
    :goto_0
    iget-object p2, p0, Landroidx/compose/ui/text/font/c1;->a:Landroidx/compose/ui/text/font/h1;

    .line 79
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->k()Landroidx/compose/ui/text/font/v0;

    .line 82
    move-result-object p4

    .line 83
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->i()I

    .line 86
    move-result p1

    .line 87
    invoke-interface {p2, p4, p1}, Landroidx/compose/ui/text/font/h1;->b(Landroidx/compose/ui/text/font/v0;I)Landroid/graphics/Typeface;

    .line 90
    move-result-object p1

    .line 91
    :goto_1
    new-instance p2, Landroidx/compose/ui/text/font/v1$b;

    .line 93
    const/4 p4, 0x0

    .line 94
    const/4 v0, 0x2

    .line 95
    invoke-direct {p2, p1, p4, v0, p3}, Landroidx/compose/ui/text/font/v1$b;-><init>(Ljava/lang/Object;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 98
    return-object p2
.end method

.class public final Landroidx/compose/ui/autofill/d;
.super Ljava/lang/Object;
.source "AndroidAutofillManager.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/ui/semantics/s;",
        "",
        "d",
        "(Landroidx/compose/ui/semantics/s;)Z",
        "e",
        "f",
        "",
        "a",
        "Ljava/lang/String;",
        "logTag",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ComposeAutofillManager"

    sput-object v0, Landroidx/compose/ui/autofill/d;->a:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/semantics/s;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/autofill/d;->d(Landroidx/compose/ui/semantics/s;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic b(Landroidx/compose/ui/semantics/s;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/autofill/d;->e(Landroidx/compose/ui/semantics/s;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic c(Landroidx/compose/ui/semantics/s;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/autofill/d;->f(Landroidx/compose/ui/semantics/s;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final d(Landroidx/compose/ui/semantics/s;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/s;->q()Landroidx/collection/r2;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->k()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Landroidx/collection/h3;->f(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/s;->q()Landroidx/collection/r2;

    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->n()Landroidx/compose/ui/semantics/j0;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, v0}, Landroidx/collection/h3;->f(Ljava/lang/Object;)Z

    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0

    .line 34
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 35
    return p0
.end method

.method private static final e(Landroidx/compose/ui/semantics/s;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/s;->q()Landroidx/collection/r2;

    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/f0;->e()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Landroidx/collection/h3;->f(Ljava/lang/Object;)Z

    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method private static final f(Landroidx/compose/ui/semantics/s;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/s;->q()Landroidx/collection/r2;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->k()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Landroidx/collection/h3;->f(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/s;->q()Landroidx/collection/r2;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->n()Landroidx/compose/ui/semantics/j0;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Landroidx/collection/h3;->f(Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 31
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/s;->q()Landroidx/collection/r2;

    .line 34
    move-result-object v0

    .line 35
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 37
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->e()Landroidx/compose/ui/semantics/j0;

    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v0, v2}, Landroidx/collection/h3;->f(Ljava/lang/Object;)Z

    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_1

    .line 47
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/s;->q()Landroidx/collection/r2;

    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->c()Landroidx/compose/ui/semantics/j0;

    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p0, v0}, Landroidx/collection/h3;->f(Ljava/lang/Object;)Z

    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_0

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const/4 p0, 0x0

    .line 63
    return p0

    .line 64
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 65
    return p0
.end method

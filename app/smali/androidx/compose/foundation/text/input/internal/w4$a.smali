.class public final Landroidx/compose/foundation/text/input/internal/w4$a;
.super Ljava/lang/Object;
.source "StatelessInputConnection.android.kt"

# interfaces
.implements Landroidx/core/view/inputmethod/c$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/w4;-><init>(Landroidx/compose/foundation/text/input/internal/b7;Landroid/view/inputmethod/EditorInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "androidx/compose/foundation/text/input/internal/w4$a",
        "Landroidx/core/view/inputmethod/c$d;",
        "Landroidx/core/view/inputmethod/d;",
        "inputContentInfo",
        "",
        "flags",
        "Landroid/os/Bundle;",
        "opts",
        "",
        "a",
        "(Landroidx/core/view/inputmethod/d;ILandroid/os/Bundle;)Z",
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
.field final synthetic a:Landroidx/compose/foundation/text/input/internal/w4;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/w4;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/w4$a;->a:Landroidx/compose/foundation/text/input/internal/w4;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/core/view/inputmethod/d;ILandroid/os/Bundle;)Z
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_1

    .line 5
    :try_start_0
    invoke-virtual {p1}, Landroidx/core/view/inputmethod/d;->e()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    invoke-virtual {p1}, Landroidx/core/view/inputmethod/d;->f()Ljava/lang/Object;

    .line 11
    move-result-object p2

    .line 12
    const-string v0, "null cannot be cast to non-null type android.os.Parcelable"

    .line 14
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    check-cast p2, Landroid/os/Parcelable;

    .line 19
    if-nez p3, :cond_0

    .line 21
    new-instance p3, Landroid/os/Bundle;

    .line 23
    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v0, Landroid/os/Bundle;

    .line 29
    invoke-direct {v0, p3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 32
    move-object p3, v0

    .line 33
    :goto_0
    const-string v0, "EXTRA_INPUT_CONTENT_INFO"

    .line 35
    invoke-virtual {p3, v0, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 38
    goto :goto_1

    .line 39
    :catch_0
    move-exception p1

    .line 40
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/w4$a;->a:Landroidx/compose/foundation/text/input/internal/w4;

    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 45
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    const/4 p1, 0x0

    .line 49
    return p1

    .line 50
    :cond_1
    :goto_1
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/w4$a;->a:Landroidx/compose/foundation/text/input/internal/w4;

    .line 52
    invoke-static {p2}, Landroidx/compose/foundation/text/input/internal/w4;->b(Landroidx/compose/foundation/text/input/internal/w4;)Landroidx/compose/foundation/text/input/internal/b7;

    .line 55
    move-result-object p2

    .line 56
    invoke-static {p1, p3}, Landroidx/compose/foundation/text/input/internal/x4;->i(Landroidx/core/view/inputmethod/d;Landroid/os/Bundle;)Lv/h;

    .line 59
    move-result-object p1

    .line 60
    invoke-interface {p2, p1}, Landroidx/compose/foundation/text/input/internal/b7;->f(Lv/h;)Z

    .line 63
    move-result p1

    .line 64
    return p1
.end method

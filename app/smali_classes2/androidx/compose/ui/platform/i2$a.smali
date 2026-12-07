.class final Landroidx/compose/ui/platform/i2$a;
.super Lkotlin/jvm/internal/Lambda;
.source "AndroidPlatformTextInputSession.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/i2;->c(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/text/input/e0;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidPlatformTextInputSession.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/InputMethodSession$createInputConnection$1$1\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,183:1\n490#2,6:184\n516#2:190\n*S KotlinDebug\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/InputMethodSession$createInputConnection$1$1\n*L\n156#1:184,6\n158#1:190\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/compose/ui/text/input/e0;",
        "closedConnection",
        "",
        "d",
        "(Landroidx/compose/ui/text/input/e0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidPlatformTextInputSession.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/InputMethodSession$createInputConnection$1$1\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,183:1\n490#2,6:184\n516#2:190\n*S KotlinDebug\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/InputMethodSession$createInputConnection$1$1\n*L\n156#1:184,6\n158#1:190\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/platform/i2;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/i2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/i2$a;->b:Landroidx/compose/ui/platform/i2;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/text/input/e0;)V
    .locals 4

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/text/input/e0;->a()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/platform/i2$a;->b:Landroidx/compose/ui/platform/i2;

    .line 6
    invoke-static {v0}, Landroidx/compose/ui/platform/i2;->a(Landroidx/compose/ui/platform/i2;)Landroidx/compose/runtime/collection/d;

    .line 9
    move-result-object v0

    .line 10
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x0

    .line 17
    :goto_0
    if-ge v2, v0, :cond_1

    .line 19
    aget-object v3, v1, v2

    .line 21
    check-cast v3, Landroidx/compose/ui/node/x2;

    .line 23
    invoke-static {v3, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v2, -0x1

    .line 34
    :goto_1
    if-ltz v2, :cond_2

    .line 36
    iget-object p1, p0, Landroidx/compose/ui/platform/i2$a;->b:Landroidx/compose/ui/platform/i2;

    .line 38
    invoke-static {p1}, Landroidx/compose/ui/platform/i2;->a(Landroidx/compose/ui/platform/i2;)Landroidx/compose/runtime/collection/d;

    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, v2}, Landroidx/compose/runtime/collection/d;->g0(I)Ljava/lang/Object;

    .line 45
    :cond_2
    iget-object p1, p0, Landroidx/compose/ui/platform/i2$a;->b:Landroidx/compose/ui/platform/i2;

    .line 47
    invoke-static {p1}, Landroidx/compose/ui/platform/i2;->a(Landroidx/compose/ui/platform/i2;)Landroidx/compose/runtime/collection/d;

    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_3

    .line 57
    iget-object p1, p0, Landroidx/compose/ui/platform/i2$a;->b:Landroidx/compose/ui/platform/i2;

    .line 59
    invoke-static {p1}, Landroidx/compose/ui/platform/i2;->b(Landroidx/compose/ui/platform/i2;)Lkotlin/jvm/functions/Function0;

    .line 62
    move-result-object p1

    .line 63
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 66
    :cond_3
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/text/input/e0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/i2$a;->d(Landroidx/compose/ui/text/input/e0;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method

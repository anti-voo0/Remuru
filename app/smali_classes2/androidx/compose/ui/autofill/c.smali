.class public final Landroidx/compose/ui/autofill/c;
.super Landroidx/compose/ui/autofill/q;
.source "AndroidAutofillManager.android.kt"

# interfaces
.implements Landroidx/compose/ui/semantics/w;
.implements Landroidx/compose/ui/focus/r;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1a
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/autofill/c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidAutofillManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofillManager.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillManager\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectList\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n*L\n1#1,346:1\n91#2,5:347\n80#3:352\n80#3:353\n35#4,5:354\n24#5:359\n*S KotlinDebug\n*F\n+ 1 AndroidAutofillManager.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillManager\n*L\n68#1:347,5\n208#1:352\n209#1:353\n211#1:354,5\n236#1:359\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B/\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J#\u0010\u0017\u001a\u00020\u00102\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J!\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008!\u0010\"J\u001b\u0010&\u001a\u00020\u00102\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00020$0#\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010(\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0000\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010*\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0000\u00a2\u0006\u0004\u0008*\u0010)J\u001f\u0010-\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+H\u0000\u00a2\u0006\u0004\u0008-\u0010.J\u0017\u0010/\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0000\u00a2\u0006\u0004\u0008/\u0010)J\u0017\u00100\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0000\u00a2\u0006\u0004\u00080\u0010)J\u000f\u00101\u001a\u00020\u0010H\u0000\u00a2\u0006\u0004\u00081\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u00102\u001a\u0004\u00083\u00104\"\u0004\u00085\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u00107R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010<R\u0016\u0010?\u001a\u00020=8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010>R\u0016\u0010B\u001a\u00020@8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u0010AR\u0016\u0010E\u001a\u00020C8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u0010DR\u0016\u0010H\u001a\u00020F8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010G\u00a8\u0006I"
    }
    d2 = {
        "Landroidx/compose/ui/autofill/c;",
        "Landroidx/compose/ui/autofill/q;",
        "Landroidx/compose/ui/semantics/w;",
        "Landroidx/compose/ui/focus/r;",
        "Landroidx/compose/ui/autofill/d0;",
        "platformAutofillManager",
        "Landroidx/compose/ui/semantics/d0;",
        "semanticsOwner",
        "Landroid/view/View;",
        "view",
        "Landroidx/compose/ui/spatial/j;",
        "rectManager",
        "",
        "packageName",
        "<init>",
        "(Landroidx/compose/ui/autofill/d0;Landroidx/compose/ui/semantics/d0;Landroid/view/View;Landroidx/compose/ui/spatial/j;Ljava/lang/String;)V",
        "",
        "c",
        "()V",
        "b",
        "Landroidx/compose/ui/focus/x0;",
        "previous",
        "current",
        "T",
        "(Landroidx/compose/ui/focus/x0;Landroidx/compose/ui/focus/x0;)V",
        "Landroidx/compose/ui/semantics/u;",
        "semanticsInfo",
        "Landroidx/compose/ui/semantics/s;",
        "previousSemanticsConfiguration",
        "a",
        "(Landroidx/compose/ui/semantics/u;Landroidx/compose/ui/semantics/s;)V",
        "Landroid/view/ViewStructure;",
        "rootViewStructure",
        "m",
        "(Landroid/view/ViewStructure;)V",
        "Landroid/util/SparseArray;",
        "Landroid/view/autofill/AutofillValue;",
        "values",
        "l",
        "(Landroid/util/SparseArray;)V",
        "n",
        "(Landroidx/compose/ui/semantics/u;)V",
        "j",
        "",
        "previousSemanticsId",
        "k",
        "(Landroidx/compose/ui/semantics/u;I)V",
        "i",
        "g",
        "h",
        "Landroidx/compose/ui/autofill/d0;",
        "f",
        "()Landroidx/compose/ui/autofill/d0;",
        "o",
        "(Landroidx/compose/ui/autofill/d0;)V",
        "Landroidx/compose/ui/semantics/d0;",
        "d",
        "Landroid/view/View;",
        "e",
        "Landroidx/compose/ui/spatial/j;",
        "Ljava/lang/String;",
        "Landroid/graphics/Rect;",
        "Landroid/graphics/Rect;",
        "reusableRect",
        "Landroid/view/autofill/AutofillId;",
        "Landroid/view/autofill/AutofillId;",
        "rootAutofillId",
        "Landroidx/collection/b2;",
        "Landroidx/collection/b2;",
        "currentlyDisplayedIDs",
        "",
        "Z",
        "pendingAutofillCommit",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidAutofillManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofillManager.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillManager\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectList\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n*L\n1#1,346:1\n91#2,5:347\n80#3:352\n80#3:353\n35#4,5:354\n24#5:359\n*S KotlinDebug\n*F\n+ 1 AndroidAutofillManager.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillManager\n*L\n68#1:347,5\n208#1:352\n209#1:353\n211#1:354,5\n236#1:359\n*E\n"
    }
.end annotation


# static fields
.field public static final k:I = 0x8


# instance fields
.field private b:Landroidx/compose/ui/autofill/d0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/semantics/d0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/ui/spatial/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Landroid/graphics/Rect;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Landroid/view/autofill/AutofillId;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Landroidx/collection/b2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/autofill/d0;Landroidx/compose/ui/semantics/d0;Landroid/view/View;Landroidx/compose/ui/spatial/j;Ljava/lang/String;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/autofill/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/semantics/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/spatial/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/autofill/q;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/autofill/c;->c:Landroidx/compose/ui/semantics/d0;

    .line 8
    iput-object p3, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 10
    iput-object p4, p0, Landroidx/compose/ui/autofill/c;->e:Landroidx/compose/ui/spatial/j;

    .line 12
    iput-object p5, p0, Landroidx/compose/ui/autofill/c;->f:Ljava/lang/String;

    .line 14
    new-instance p1, Landroid/graphics/Rect;

    .line 16
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 19
    iput-object p1, p0, Landroidx/compose/ui/autofill/c;->g:Landroid/graphics/Rect;

    .line 21
    const/4 p1, 0x1

    .line 22
    invoke-virtual {p3, p1}, Landroid/view/View;->setImportantForAutofill(I)V

    .line 25
    invoke-static {p3}, Landroidx/compose/ui/platform/coreshims/d;->a(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/a;

    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Landroidx/compose/ui/platform/coreshims/a;->a()Landroid/view/autofill/AutofillId;

    .line 32
    move-result-object p2

    .line 33
    if-eqz p2, :cond_0

    .line 35
    iput-object p2, p0, Landroidx/compose/ui/autofill/c;->h:Landroid/view/autofill/AutofillId;

    .line 37
    new-instance p2, Landroidx/collection/b2;

    .line 39
    const/4 p3, 0x0

    .line 40
    const/4 p4, 0x0

    .line 41
    invoke-direct {p2, p3, p1, p4}, Landroidx/collection/b2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 44
    iput-object p2, p0, Landroidx/compose/ui/autofill/c;->i:Landroidx/collection/b2;

    .line 46
    return-void

    .line 47
    :cond_0
    const-string p1, "Required value was null."

    .line 49
    invoke-static {p1}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 52
    move-result-object p1

    .line 53
    throw p1
.end method

.method public static final synthetic d(Landroidx/compose/ui/autofill/c;)Landroid/graphics/Rect;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/autofill/c;->g:Landroid/graphics/Rect;

    .line 3
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/ui/autofill/c;)Landroid/view/View;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 3
    return-object p0
.end method


# virtual methods
.method public T(Landroidx/compose/ui/focus/x0;Landroidx/compose/ui/focus/x0;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/focus/x0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/focus/x0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_0

    .line 4
    invoke-static {p1}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_0

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->x0()Landroidx/compose/ui/semantics/s;

    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    invoke-static {v1}, Landroidx/compose/ui/autofill/d;->a(Landroidx/compose/ui/semantics/s;)Z

    .line 19
    move-result v1

    .line 20
    if-ne v1, v0, :cond_0

    .line 22
    iget-object v1, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 24
    iget-object v2, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 26
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 29
    move-result p1

    .line 30
    invoke-interface {v1, v2, p1}, Landroidx/compose/ui/autofill/d0;->c(Landroid/view/View;I)V

    .line 33
    :cond_0
    if-eqz p2, :cond_1

    .line 35
    invoke-static {p2}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_1

    .line 41
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->x0()Landroidx/compose/ui/semantics/s;

    .line 44
    move-result-object p2

    .line 45
    if-eqz p2, :cond_1

    .line 47
    invoke-static {p2}, Landroidx/compose/ui/autofill/d;->a(Landroidx/compose/ui/semantics/s;)Z

    .line 50
    move-result p2

    .line 51
    if-ne p2, v0, :cond_1

    .line 53
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 56
    move-result p1

    .line 57
    iget-object p2, p0, Landroidx/compose/ui/autofill/c;->e:Landroidx/compose/ui/spatial/j;

    .line 59
    invoke-virtual {p2}, Landroidx/compose/ui/spatial/j;->f()Landroidx/compose/ui/spatial/e;

    .line 62
    move-result-object p2

    .line 63
    new-instance v0, Landroidx/compose/ui/autofill/c$b;

    .line 65
    invoke-direct {v0, p0, p1}, Landroidx/compose/ui/autofill/c$b;-><init>(Landroidx/compose/ui/autofill/c;I)V

    .line 68
    invoke-virtual {p2, p1, v0}, Landroidx/compose/ui/spatial/e;->G(ILkotlin/jvm/functions/Function4;)Z

    .line 71
    :cond_1
    return-void
.end method

.method public a(Landroidx/compose/ui/semantics/u;Landroidx/compose/ui/semantics/s;)V
    .locals 8
    .param p1    # Landroidx/compose/ui/semantics/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/semantics/s;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/semantics/u;->x0()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 8
    move-result p1

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p2, :cond_0

    .line 12
    sget-object v2, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 14
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->p()Landroidx/compose/ui/semantics/j0;

    .line 17
    move-result-object v2

    .line 18
    invoke-static {p2, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Landroidx/compose/ui/text/f;

    .line 24
    if-eqz v2, :cond_0

    .line 26
    invoke-virtual {v2}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 29
    move-result-object v2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v2, v1

    .line 32
    :goto_0
    if-eqz v0, :cond_1

    .line 34
    sget-object v3, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 36
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/f0;->p()Landroidx/compose/ui/semantics/j0;

    .line 39
    move-result-object v3

    .line 40
    invoke-static {v0, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Landroidx/compose/ui/text/f;

    .line 46
    if-eqz v3, :cond_1

    .line 48
    invoke-virtual {v3}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 51
    move-result-object v3

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move-object v3, v1

    .line 54
    :goto_1
    const/4 v4, 0x0

    .line 55
    const/4 v5, 0x1

    .line 56
    if-eq v2, v3, :cond_4

    .line 58
    if-nez v2, :cond_2

    .line 60
    iget-object v2, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 62
    iget-object v3, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 64
    invoke-interface {v2, v3, p1, v5}, Landroidx/compose/ui/autofill/d0;->e(Landroid/view/View;IZ)V

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    if-nez v3, :cond_3

    .line 70
    iget-object v2, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 72
    iget-object v3, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 74
    invoke-interface {v2, v3, p1, v4}, Landroidx/compose/ui/autofill/d0;->e(Landroid/view/View;IZ)V

    .line 77
    goto :goto_2

    .line 78
    :cond_3
    sget-object v2, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 80
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->c()Landroidx/compose/ui/semantics/j0;

    .line 83
    move-result-object v2

    .line 84
    invoke-static {v0, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 87
    move-result-object v2

    .line 88
    check-cast v2, Landroidx/compose/ui/autofill/x;

    .line 90
    sget-object v6, Landroidx/compose/ui/autofill/x;->a:Landroidx/compose/ui/autofill/x$a;

    .line 92
    invoke-virtual {v6}, Landroidx/compose/ui/autofill/x$a;->d()Landroidx/compose/ui/autofill/x;

    .line 95
    move-result-object v6

    .line 96
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_4

    .line 102
    iget-object v2, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 104
    iget-object v6, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 106
    sget-object v7, Landroidx/compose/ui/autofill/k;->a:Landroidx/compose/ui/autofill/k;

    .line 108
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    invoke-static {v3}, Landroidx/compose/ui/autofill/w;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    move-result-object v3

    .line 115
    invoke-static {v3}, Landroid/view/autofill/AutofillValue;->forText(Ljava/lang/CharSequence;)Landroid/view/autofill/AutofillValue;

    .line 118
    move-result-object v3

    .line 119
    invoke-interface {v2, v6, p1, v3}, Landroidx/compose/ui/autofill/d0;->a(Landroid/view/View;ILandroid/view/autofill/AutofillValue;)V

    .line 122
    :cond_4
    :goto_2
    if-eqz p2, :cond_5

    .line 124
    sget-object v2, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 126
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->S()Landroidx/compose/ui/semantics/j0;

    .line 129
    move-result-object v2

    .line 130
    invoke-static {p2, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 133
    move-result-object v2

    .line 134
    check-cast v2, Lx0/a;

    .line 136
    goto :goto_3

    .line 137
    :cond_5
    move-object v2, v1

    .line 138
    :goto_3
    if-eqz v0, :cond_6

    .line 140
    sget-object v3, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 142
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/f0;->S()Landroidx/compose/ui/semantics/j0;

    .line 145
    move-result-object v3

    .line 146
    invoke-static {v0, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 149
    move-result-object v3

    .line 150
    check-cast v3, Lx0/a;

    .line 152
    goto :goto_4

    .line 153
    :cond_6
    move-object v3, v1

    .line 154
    :goto_4
    if-eq v2, v3, :cond_b

    .line 156
    if-nez v2, :cond_7

    .line 158
    iget-object v2, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 160
    iget-object v3, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 162
    invoke-interface {v2, v3, p1, v5}, Landroidx/compose/ui/autofill/d0;->e(Landroid/view/View;IZ)V

    .line 165
    goto :goto_6

    .line 166
    :cond_7
    if-nez v3, :cond_8

    .line 168
    iget-object v2, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 170
    iget-object v3, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 172
    invoke-interface {v2, v3, p1, v4}, Landroidx/compose/ui/autofill/d0;->e(Landroid/view/View;IZ)V

    .line 175
    goto :goto_6

    .line 176
    :cond_8
    sget-object v2, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 178
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->c()Landroidx/compose/ui/semantics/j0;

    .line 181
    move-result-object v2

    .line 182
    invoke-static {v0, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 185
    move-result-object v2

    .line 186
    check-cast v2, Landroidx/compose/ui/autofill/x;

    .line 188
    sget-object v6, Landroidx/compose/ui/autofill/x;->a:Landroidx/compose/ui/autofill/x$a;

    .line 190
    invoke-virtual {v6}, Landroidx/compose/ui/autofill/x$a;->e()Landroidx/compose/ui/autofill/x;

    .line 193
    move-result-object v6

    .line 194
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 197
    move-result v2

    .line 198
    if-eqz v2, :cond_b

    .line 200
    sget-object v2, Landroidx/compose/ui/autofill/c$a;->a:[I

    .line 202
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 205
    move-result v3

    .line 206
    aget v2, v2, v3

    .line 208
    if-eq v2, v5, :cond_a

    .line 210
    const/4 v3, 0x2

    .line 211
    if-eq v2, v3, :cond_9

    .line 213
    move-object v2, v1

    .line 214
    goto :goto_5

    .line 215
    :cond_9
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 217
    goto :goto_5

    .line 218
    :cond_a
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 220
    :goto_5
    if-eqz v2, :cond_b

    .line 222
    iget-object v3, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 224
    iget-object v6, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 226
    sget-object v7, Landroidx/compose/ui/autofill/k;->a:Landroidx/compose/ui/autofill/k;

    .line 228
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 231
    move-result v2

    .line 232
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    invoke-static {v2}, Landroid/view/autofill/AutofillValue;->forToggle(Z)Landroid/view/autofill/AutofillValue;

    .line 238
    move-result-object v2

    .line 239
    invoke-interface {v3, v6, p1, v2}, Landroidx/compose/ui/autofill/d0;->a(Landroid/view/View;ILandroid/view/autofill/AutofillValue;)V

    .line 242
    :cond_b
    :goto_6
    if-eqz p2, :cond_c

    .line 244
    sget-object v2, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 246
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->i()Landroidx/compose/ui/semantics/j0;

    .line 249
    move-result-object v2

    .line 250
    invoke-static {p2, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 253
    move-result-object v2

    .line 254
    check-cast v2, Landroidx/compose/ui/autofill/b0;

    .line 256
    goto :goto_7

    .line 257
    :cond_c
    move-object v2, v1

    .line 258
    :goto_7
    if-eqz v0, :cond_d

    .line 260
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 262
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->i()Landroidx/compose/ui/semantics/j0;

    .line 265
    move-result-object v1

    .line 266
    invoke-static {v0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 269
    move-result-object v1

    .line 270
    check-cast v1, Landroidx/compose/ui/autofill/b0;

    .line 272
    :cond_d
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 275
    move-result v3

    .line 276
    if-nez v3, :cond_10

    .line 278
    if-nez v2, :cond_e

    .line 280
    iget-object v1, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 282
    iget-object v2, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 284
    invoke-interface {v1, v2, p1, v5}, Landroidx/compose/ui/autofill/d0;->e(Landroid/view/View;IZ)V

    .line 287
    goto :goto_8

    .line 288
    :cond_e
    if-nez v1, :cond_f

    .line 290
    iget-object v1, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 292
    iget-object v2, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 294
    invoke-interface {v1, v2, p1, v4}, Landroidx/compose/ui/autofill/d0;->e(Landroid/view/View;IZ)V

    .line 297
    goto :goto_8

    .line 298
    :cond_f
    iget-object v2, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 300
    iget-object v3, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 302
    check-cast v1, Landroidx/compose/ui/autofill/i;

    .line 304
    invoke-virtual {v1}, Landroidx/compose/ui/autofill/i;->g()Landroid/view/autofill/AutofillValue;

    .line 307
    move-result-object v1

    .line 308
    invoke-interface {v2, v3, p1, v1}, Landroidx/compose/ui/autofill/d0;->a(Landroid/view/View;ILandroid/view/autofill/AutofillValue;)V

    .line 311
    :cond_10
    :goto_8
    if-eqz p2, :cond_11

    .line 313
    invoke-static {p2}, Landroidx/compose/ui/autofill/d;->b(Landroidx/compose/ui/semantics/s;)Z

    .line 316
    move-result p2

    .line 317
    if-ne p2, v5, :cond_11

    .line 319
    move p2, v5

    .line 320
    goto :goto_9

    .line 321
    :cond_11
    move p2, v4

    .line 322
    :goto_9
    if-eqz v0, :cond_12

    .line 324
    invoke-static {v0}, Landroidx/compose/ui/autofill/d;->b(Landroidx/compose/ui/semantics/s;)Z

    .line 327
    move-result v0

    .line 328
    if-ne v0, v5, :cond_12

    .line 330
    move v4, v5

    .line 331
    :cond_12
    if-eq p2, v4, :cond_14

    .line 333
    if-eqz v4, :cond_13

    .line 335
    iget-object p2, p0, Landroidx/compose/ui/autofill/c;->i:Landroidx/collection/b2;

    .line 337
    invoke-virtual {p2, p1}, Landroidx/collection/b2;->G(I)Z

    .line 340
    return-void

    .line 341
    :cond_13
    iget-object p2, p0, Landroidx/compose/ui/autofill/c;->i:Landroidx/collection/b2;

    .line 343
    invoke-virtual {p2, p1}, Landroidx/collection/b2;->X(I)Z

    .line 346
    :cond_14
    return-void
.end method

.method public b()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/autofill/d0;->cancel()V

    .line 6
    return-void
.end method

.method public c()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/autofill/d0;->commit()V

    .line 6
    return-void
.end method

.method public final f()Landroidx/compose/ui/autofill/d0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 3
    return-object v0
.end method

.method public final g(Landroidx/compose/ui/semantics/u;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/semantics/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->i:Landroidx/collection/b2;

    .line 3
    invoke-interface {p1}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/collection/b2;->X(I)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 15
    iget-object v1, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 17
    invoke-interface {p1}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 20
    move-result p1

    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-interface {v0, v1, p1, v2}, Landroidx/compose/ui/autofill/d0;->e(Landroid/view/View;IZ)V

    .line 25
    :cond_0
    return-void
.end method

.method public final h()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->i:Landroidx/collection/b2;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/s0;->p()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-boolean v0, p0, Landroidx/compose/ui/autofill/c;->j:Z

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 15
    invoke-interface {v0}, Landroidx/compose/ui/autofill/d0;->commit()V

    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, Landroidx/compose/ui/autofill/c;->j:Z

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->i:Landroidx/collection/b2;

    .line 23
    invoke-virtual {v0}, Landroidx/collection/s0;->q()Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    const/4 v0, 0x1

    .line 30
    iput-boolean v0, p0, Landroidx/compose/ui/autofill/c;->j:Z

    .line 32
    :cond_1
    return-void
.end method

.method public final i(Landroidx/compose/ui/semantics/u;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/semantics/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->i:Landroidx/collection/b2;

    .line 3
    invoke-interface {p1}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/collection/b2;->X(I)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 15
    iget-object v1, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 17
    invoke-interface {p1}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 20
    move-result p1

    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-interface {v0, v1, p1, v2}, Landroidx/compose/ui/autofill/d0;->e(Landroid/view/View;IZ)V

    .line 25
    :cond_0
    return-void
.end method

.method public final j(Landroidx/compose/ui/semantics/u;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/semantics/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/semantics/u;->x0()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {v0}, Landroidx/compose/ui/autofill/d;->b(Landroidx/compose/ui/semantics/s;)Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->i:Landroidx/collection/b2;

    .line 16
    invoke-interface {p1}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 19
    move-result v2

    .line 20
    invoke-virtual {v0, v2}, Landroidx/collection/b2;->G(I)Z

    .line 23
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 25
    iget-object v2, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 27
    invoke-interface {p1}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 30
    move-result p1

    .line 31
    invoke-interface {v0, v2, p1, v1}, Landroidx/compose/ui/autofill/d0;->e(Landroid/view/View;IZ)V

    .line 34
    :cond_0
    return-void
.end method

.method public final k(Landroidx/compose/ui/semantics/u;I)V
    .locals 3
    .param p1    # Landroidx/compose/ui/semantics/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->i:Landroidx/collection/b2;

    .line 3
    invoke-virtual {v0, p2}, Landroidx/collection/b2;->X(I)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-interface {v0, v1, p2, v2}, Landroidx/compose/ui/autofill/d0;->e(Landroid/view/View;IZ)V

    .line 17
    :cond_0
    invoke-interface {p1}, Landroidx/compose/ui/semantics/u;->x0()Landroidx/compose/ui/semantics/s;

    .line 20
    move-result-object p2

    .line 21
    if-eqz p2, :cond_1

    .line 23
    invoke-static {p2}, Landroidx/compose/ui/autofill/d;->b(Landroidx/compose/ui/semantics/s;)Z

    .line 26
    move-result p2

    .line 27
    const/4 v0, 0x1

    .line 28
    if-ne p2, v0, :cond_1

    .line 30
    iget-object p2, p0, Landroidx/compose/ui/autofill/c;->i:Landroidx/collection/b2;

    .line 32
    invoke-interface {p1}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 35
    move-result v1

    .line 36
    invoke-virtual {p2, v1}, Landroidx/collection/b2;->G(I)Z

    .line 39
    iget-object p2, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 41
    iget-object v1, p0, Landroidx/compose/ui/autofill/c;->d:Landroid/view/View;

    .line 43
    invoke-interface {p1}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 46
    move-result p1

    .line 47
    invoke-interface {p2, v1, p1, v0}, Landroidx/compose/ui/autofill/d0;->e(Landroid/view/View;IZ)V

    .line 50
    :cond_1
    return-void
.end method

.method public final l(Landroid/util/SparseArray;)V
    .locals 10
    .param p1    # Landroid/util/SparseArray;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Landroid/view/autofill/AutofillValue;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_2

    .line 8
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 11
    move-result v2

    .line 12
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v3

    .line 16
    check-cast v3, Landroid/view/autofill/AutofillValue;

    .line 18
    iget-object v4, p0, Landroidx/compose/ui/autofill/c;->c:Landroidx/compose/ui/semantics/d0;

    .line 20
    invoke-virtual {v4, v2}, Landroidx/compose/ui/semantics/d0;->a(I)Landroidx/compose/ui/semantics/u;

    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_1

    .line 26
    invoke-interface {v2}, Landroidx/compose/ui/semantics/u;->x0()Landroidx/compose/ui/semantics/s;

    .line 29
    move-result-object v2

    .line 30
    if-eqz v2, :cond_1

    .line 32
    sget-object v4, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 34
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/r;->k()Landroidx/compose/ui/semantics/j0;

    .line 37
    move-result-object v5

    .line 38
    invoke-static {v2, v5}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 41
    move-result-object v5

    .line 42
    check-cast v5, Landroidx/compose/ui/semantics/a;

    .line 44
    if-eqz v5, :cond_0

    .line 46
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 49
    move-result-object v5

    .line 50
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 52
    if-eqz v5, :cond_0

    .line 54
    new-instance v6, Landroidx/compose/ui/text/f;

    .line 56
    sget-object v7, Landroidx/compose/ui/autofill/k;->a:Landroidx/compose/ui/autofill/k;

    .line 58
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    invoke-virtual {v3}, Landroid/view/autofill/AutofillValue;->getTextValue()Ljava/lang/CharSequence;

    .line 64
    move-result-object v7

    .line 65
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 68
    move-result-object v7

    .line 69
    const/4 v8, 0x2

    .line 70
    const/4 v9, 0x0

    .line 71
    invoke-direct {v6, v7, v9, v8, v9}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 74
    invoke-interface {v5, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    move-result-object v5

    .line 78
    check-cast v5, Ljava/lang/Boolean;

    .line 80
    :cond_0
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/r;->n()Landroidx/compose/ui/semantics/j0;

    .line 83
    move-result-object v4

    .line 84
    invoke-static {v2, v4}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 87
    move-result-object v2

    .line 88
    check-cast v2, Landroidx/compose/ui/semantics/a;

    .line 90
    if-eqz v2, :cond_1

    .line 92
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 95
    move-result-object v2

    .line 96
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 98
    if-eqz v2, :cond_1

    .line 100
    new-instance v4, Landroidx/compose/ui/autofill/i;

    .line 102
    invoke-direct {v4, v3}, Landroidx/compose/ui/autofill/i;-><init>(Landroid/view/autofill/AutofillValue;)V

    .line 105
    invoke-interface {v2, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    move-result-object v2

    .line 109
    check-cast v2, Ljava/lang/Boolean;

    .line 111
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 113
    goto :goto_0

    .line 114
    :cond_2
    return-void
.end method

.method public final m(Landroid/view/ViewStructure;)V
    .locals 11
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/autofill/k;->a:Landroidx/compose/ui/autofill/k;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/autofill/c;->c:Landroidx/compose/ui/semantics/d0;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/d0;->c()Landroidx/compose/ui/semantics/u;

    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Landroidx/compose/ui/autofill/c;->h:Landroid/view/autofill/AutofillId;

    .line 11
    iget-object v3, p0, Landroidx/compose/ui/autofill/c;->f:Ljava/lang/String;

    .line 13
    iget-object v4, p0, Landroidx/compose/ui/autofill/c;->e:Landroidx/compose/ui/spatial/j;

    .line 15
    invoke-static {p1, v1, v2, v3, v4}, Landroidx/compose/ui/autofill/f0;->a(Landroid/view/ViewStructure;Landroidx/compose/ui/semantics/u;Landroid/view/autofill/AutofillId;Ljava/lang/String;Landroidx/compose/ui/spatial/j;)V

    .line 18
    invoke-static {v1, p1}, Landroidx/collection/a3;->i(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/n2;

    .line 21
    move-result-object p1

    .line 22
    :cond_0
    invoke-virtual {p1}, Landroidx/collection/z2;->I()Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_4

    .line 28
    iget v1, p1, Landroidx/collection/z2;->b:I

    .line 30
    const/4 v2, 0x1

    .line 31
    sub-int/2addr v1, v2

    .line 32
    invoke-virtual {p1, v1}, Landroidx/collection/n2;->J0(I)Ljava/lang/Object;

    .line 35
    move-result-object v1

    .line 36
    const-string v3, "null cannot be cast to non-null type android.view.ViewStructure"

    .line 38
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    check-cast v1, Landroid/view/ViewStructure;

    .line 43
    iget v3, p1, Landroidx/collection/z2;->b:I

    .line 45
    sub-int/2addr v3, v2

    .line 46
    invoke-virtual {p1, v3}, Landroidx/collection/n2;->J0(I)Ljava/lang/Object;

    .line 49
    move-result-object v3

    .line 50
    const-string v4, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo"

    .line 52
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    check-cast v3, Landroidx/compose/ui/semantics/u;

    .line 57
    invoke-interface {v3}, Landroidx/compose/ui/semantics/u;->y0()Ljava/util/List;

    .line 60
    move-result-object v3

    .line 61
    move-object v4, v3

    .line 62
    check-cast v4, Ljava/util/Collection;

    .line 64
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 67
    move-result v4

    .line 68
    const/4 v5, 0x0

    .line 69
    :goto_0
    if-ge v5, v4, :cond_0

    .line 71
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    move-result-object v6

    .line 75
    check-cast v6, Landroidx/compose/ui/semantics/u;

    .line 77
    invoke-interface {v6}, Landroidx/compose/ui/layout/q0;->c0()Z

    .line 80
    move-result v7

    .line 81
    if-nez v7, :cond_3

    .line 83
    invoke-interface {v6}, Landroidx/compose/ui/layout/q0;->z()Z

    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_3

    .line 89
    invoke-interface {v6}, Landroidx/compose/ui/layout/q0;->b0()Z

    .line 92
    move-result v7

    .line 93
    if-nez v7, :cond_1

    .line 95
    goto :goto_1

    .line 96
    :cond_1
    invoke-interface {v6}, Landroidx/compose/ui/semantics/u;->x0()Landroidx/compose/ui/semantics/s;

    .line 99
    move-result-object v7

    .line 100
    if-eqz v7, :cond_2

    .line 102
    invoke-static {v7}, Landroidx/compose/ui/autofill/d;->c(Landroidx/compose/ui/semantics/s;)Z

    .line 105
    move-result v7

    .line 106
    if-ne v7, v2, :cond_2

    .line 108
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    invoke-virtual {v1, v2}, Landroid/view/ViewStructure;->addChildCount(I)I

    .line 114
    move-result v7

    .line 115
    invoke-virtual {v1, v7}, Landroid/view/ViewStructure;->newChild(I)Landroid/view/ViewStructure;

    .line 118
    move-result-object v7

    .line 119
    iget-object v8, p0, Landroidx/compose/ui/autofill/c;->h:Landroid/view/autofill/AutofillId;

    .line 121
    iget-object v9, p0, Landroidx/compose/ui/autofill/c;->f:Ljava/lang/String;

    .line 123
    iget-object v10, p0, Landroidx/compose/ui/autofill/c;->e:Landroidx/compose/ui/spatial/j;

    .line 125
    invoke-static {v7, v6, v8, v9, v10}, Landroidx/compose/ui/autofill/f0;->a(Landroid/view/ViewStructure;Landroidx/compose/ui/semantics/u;Landroid/view/autofill/AutofillId;Ljava/lang/String;Landroidx/compose/ui/spatial/j;)V

    .line 128
    invoke-virtual {p1, v6}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 131
    invoke-virtual {p1, v7}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 134
    goto :goto_1

    .line 135
    :cond_2
    invoke-virtual {p1, v6}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 138
    invoke-virtual {p1, v1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 141
    :cond_3
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 143
    goto :goto_0

    .line 144
    :cond_4
    return-void
.end method

.method public final n(Landroidx/compose/ui/semantics/u;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/semantics/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/c;->e:Landroidx/compose/ui/spatial/j;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/j;->f()Landroidx/compose/ui/spatial/e;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 10
    move-result v1

    .line 11
    new-instance v2, Landroidx/compose/ui/autofill/c$c;

    .line 13
    invoke-direct {v2, p0, p1}, Landroidx/compose/ui/autofill/c$c;-><init>(Landroidx/compose/ui/autofill/c;Landroidx/compose/ui/semantics/u;)V

    .line 16
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/spatial/e;->G(ILkotlin/jvm/functions/Function4;)Z

    .line 19
    return-void
.end method

.method public final o(Landroidx/compose/ui/autofill/d0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/autofill/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/autofill/c;->b:Landroidx/compose/ui/autofill/d0;

    .line 3
    return-void
.end method

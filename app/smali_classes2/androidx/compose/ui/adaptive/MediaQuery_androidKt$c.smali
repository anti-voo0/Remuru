.class final Landroidx/compose/ui/adaptive/MediaQuery_androidKt$c;
.super Lkotlin/jvm/internal/Lambda;
.source "MediaQuery.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/adaptive/MediaQuery_androidKt;->t(Landroid/content/Context;Landroid/view/View;Landroidx/compose/ui/platform/s5;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/runtime/s1;",
        "Landroidx/compose/runtime/r1;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMediaQuery.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$3$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,297:1\n68#2,5:298\n*S KotlinDebug\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$3$1\n*L\n169#1:298,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/runtime/s1;",
        "Landroidx/compose/runtime/r1;",
        "e",
        "(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;"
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
        "SMAP\nMediaQuery.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$3$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,297:1\n68#2,5:298\n*S KotlinDebug\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$3$1\n*L\n169#1:298,5\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroid/view/View;

.field final synthetic c:Landroidx/compose/ui/adaptive/b;


# direct methods
.method constructor <init>(Landroid/view/View;Landroidx/compose/ui/adaptive/b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$c;->b:Landroid/view/View;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$c;->c:Landroidx/compose/ui/adaptive/b;

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method

.method public static synthetic d(Landroidx/compose/ui/adaptive/b;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$c;->h(Landroidx/compose/ui/adaptive/b;Landroid/view/View;)V

    .line 4
    return-void
.end method

.method private static final h(Landroidx/compose/ui/adaptive/b;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/core/view/y1;->t0(Landroid/view/View;)Landroidx/core/view/o3;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Landroidx/compose/ui/adaptive/MediaQuery_androidKt;->e(Landroidx/core/view/o3;)Z

    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Landroidx/compose/ui/adaptive/b;->q(Z)V

    .line 12
    return-void
.end method


# virtual methods
.method public final e(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$c;->c:Landroidx/compose/ui/adaptive/b;

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$c;->b:Landroid/view/View;

    .line 5
    new-instance v1, Landroidx/compose/ui/adaptive/a;

    .line 7
    invoke-direct {v1, p1, v0}, Landroidx/compose/ui/adaptive/a;-><init>(Landroidx/compose/ui/adaptive/b;Landroid/view/View;)V

    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 17
    iget-object p1, p0, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$c;->b:Landroid/view/View;

    .line 19
    new-instance v0, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$c$a;

    .line 21
    invoke-direct {v0, p1, v1}, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$c$a;-><init>(Landroid/view/View;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 24
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$c;->e(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

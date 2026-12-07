.class final synthetic Landroidx/compose/foundation/text/input/internal/e4$a;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "LegacyPlatformTextInputServiceAdapter.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/text/input/internal/e4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1018
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/FunctionReferenceImpl;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/view/View;",
        "Landroidx/compose/foundation/text/input/internal/v3;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/compose/foundation/text/input/internal/e4$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/e4$a;

    .line 3
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/e4$a;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/input/internal/e4$a;->a:Landroidx/compose/foundation/text/input/internal/e4$a;

    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 6

    .prologue
    .line 1
    const-string v4, "<init>(Landroid/view/View;)V"

    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    const-class v2, Landroidx/compose/foundation/text/input/internal/v3;

    .line 7
    const-string v3, "<init>"

    .line 9
    move-object v0, p0

    .line 10
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/FunctionReferenceImpl;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final i(Landroid/view/View;)Landroidx/compose/foundation/text/input/internal/v3;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/v3;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/text/input/internal/v3;-><init>(Landroid/view/View;)V

    .line 6
    return-object v0
.end method

.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    check-cast p1, Landroid/view/View;

    .line 3
    new-instance v0, Landroidx/compose/foundation/text/input/internal/v3;

    .line 5
    invoke-direct {v0, p1}, Landroidx/compose/foundation/text/input/internal/v3;-><init>(Landroid/view/View;)V

    .line 8
    return-object v0
.end method

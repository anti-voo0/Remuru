.class public final Landroidx/navigationevent/compose/b0$a;
.super Ljava/lang/Object;
.source "Effects.kt"

# interfaces
.implements Landroidx/compose/runtime/r1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigationevent/compose/b0;->w(Landroidx/navigationevent/compose/d0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 NavigationEventHandler.kt\nandroidx/navigationevent/compose/NavigationEventHandlerKt\n*L\n1#1,69:1\n124#2,3:70\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005\u00b8\u0006\u0000"
    }
    d2 = {
        "androidx/compose/runtime/s1$a",
        "Landroidx/compose/runtime/r1;",
        "",
        "dispose",
        "()V",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 NavigationEventHandler.kt\nandroidx/navigationevent/compose/NavigationEventHandlerKt\n*L\n1#1,69:1\n124#2,3:70\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/navigationevent/compose/g;

.field final synthetic b:Landroidx/navigationevent/compose/d0;


# direct methods
.method public constructor <init>(Landroidx/navigationevent/compose/g;Landroidx/navigationevent/compose/d0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigationevent/compose/b0$a;->a:Landroidx/navigationevent/compose/g;

    .line 3
    iput-object p2, p0, Landroidx/navigationevent/compose/b0$a;->b:Landroidx/navigationevent/compose/d0;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/b0$a;->a:Landroidx/navigationevent/compose/g;

    .line 3
    invoke-virtual {v0}, Landroidx/navigationevent/e;->x()V

    .line 6
    iget-object v0, p0, Landroidx/navigationevent/compose/b0$a;->b:Landroidx/navigationevent/compose/d0;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroidx/navigationevent/compose/d0;->i(Landroidx/navigationevent/e;)V

    .line 12
    return-void
.end method

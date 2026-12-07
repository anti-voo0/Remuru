.class public final Landroidx/navigation/compose/m$a$b;
.super Ljava/lang/Object;
.source "Effects.kt"

# interfaces
.implements Landroidx/compose/runtime/r1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigation/compose/m$a;->e(Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$1$2\n*L\n1#1,490:1\n59#2,3:491\n*E\n"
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
        "runtime_release"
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
        "SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$1$2\n*L\n1#1,490:1\n59#2,3:491\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/navigation/compose/n;

.field final synthetic b:Landroidx/navigation/p0;

.field final synthetic c:Landroidx/compose/runtime/snapshots/SnapshotStateList;


# direct methods
.method public constructor <init>(Landroidx/navigation/compose/n;Landroidx/navigation/p0;Landroidx/compose/runtime/snapshots/SnapshotStateList;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/compose/m$a$b;->a:Landroidx/navigation/compose/n;

    .line 3
    iput-object p2, p0, Landroidx/navigation/compose/m$a$b;->b:Landroidx/navigation/p0;

    .line 5
    iput-object p3, p0, Landroidx/navigation/compose/m$a$b;->c:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/m$a$b;->a:Landroidx/navigation/compose/n;

    .line 3
    iget-object v1, p0, Landroidx/navigation/compose/m$a$b;->b:Landroidx/navigation/p0;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/navigation/compose/n;->u(Landroidx/navigation/p0;)V

    .line 8
    iget-object v0, p0, Landroidx/navigation/compose/m$a$b;->c:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 10
    iget-object v1, p0, Landroidx/navigation/compose/m$a$b;->b:Landroidx/navigation/p0;

    .line 12
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->remove(Ljava/lang/Object;)Z

    .line 15
    return-void
.end method

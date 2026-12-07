.class public final Landroidx/navigation/compose/a;
.super Landroidx/lifecycle/g2;
.source "NavBackStackEntryProvider.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavBackStackEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryProvider.kt\nandroidx/navigation/compose/BackStackEntryIdViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u000c\u001a\u00020\t8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000b\u001a\u0004\u0008\r\u0010\u000eR(\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0012\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/navigation/compose/a;",
        "Landroidx/lifecycle/g2;",
        "Landroidx/lifecycle/m1;",
        "handle",
        "<init>",
        "(Landroidx/lifecycle/m1;)V",
        "",
        "onCleared",
        "()V",
        "",
        "a",
        "Ljava/lang/String;",
        "IdKey",
        "b",
        "()Ljava/lang/String;",
        "id",
        "Le3/c;",
        "Landroidx/compose/runtime/saveable/n;",
        "c",
        "Le3/c;",
        "()Le3/c;",
        "d",
        "(Le3/c;)V",
        "saveableStateHolderRef",
        "navigation-compose_release"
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
        "SMAP\nNavBackStackEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryProvider.kt\nandroidx/navigation/compose/BackStackEntryIdViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public c:Le3/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Le3/c<",
            "Landroidx/compose/runtime/saveable/n;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/lifecycle/m1;)V
    .locals 2
    .param p1    # Landroidx/lifecycle/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/g2;-><init>()V

    .line 4
    const-string v0, "SaveableStateHolder_BackStackEntryKey"

    .line 6
    iput-object v0, p0, Landroidx/navigation/compose/a;->a:Ljava/lang/String;

    .line 8
    invoke-virtual {p1, v0}, Landroidx/lifecycle/m1;->e(Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Ljava/lang/String;

    .line 14
    if-nez v1, :cond_0

    .line 16
    invoke-static {}, Le3/b;->d()Ljava/lang/String;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/m1;->n(Ljava/lang/String;Ljava/lang/Object;)V

    .line 23
    :cond_0
    iput-object v1, p0, Landroidx/navigation/compose/a;->b:Ljava/lang/String;

    .line 25
    return-void
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/a;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final c()Le3/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Le3/c<",
            "Landroidx/compose/runtime/saveable/n;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/a;->c:Le3/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "saveableStateHolderRef"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final d(Le3/c;)V
    .locals 0
    .param p1    # Le3/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le3/c<",
            "Landroidx/compose/runtime/saveable/n;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/compose/a;->c:Le3/c;

    .line 3
    return-void
.end method

.method protected onCleared()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/lifecycle/g2;->onCleared()V

    .line 4
    invoke-virtual {p0}, Landroidx/navigation/compose/a;->c()Le3/c;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Le3/c;->b()Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroidx/compose/runtime/saveable/n;

    .line 14
    if-eqz v0, :cond_0

    .line 16
    iget-object v1, p0, Landroidx/navigation/compose/a;->b:Ljava/lang/String;

    .line 18
    invoke-interface {v0, v1}, Landroidx/compose/runtime/saveable/n;->d(Ljava/lang/Object;)V

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroidx/navigation/compose/a;->c()Le3/c;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Le3/c;->a()V

    .line 28
    return-void
.end method

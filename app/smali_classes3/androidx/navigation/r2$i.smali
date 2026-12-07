.class public final Landroidx/navigation/r2$i;
.super Ljava/lang/Object;
.source "NavGraphViewModelLazy.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigation/r2;->h(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function0<",
        "Landroidx/navigation/p0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0xb0
.end annotation


# instance fields
.field final synthetic a:Landroidx/fragment/app/Fragment;

.field final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/r2$i;->a:Landroidx/fragment/app/Fragment;

    .line 3
    iput-object p2, p0, Landroidx/navigation/r2$i;->b:Ljava/lang/String;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d()Landroidx/navigation/p0;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/r2$i;->a:Landroidx/fragment/app/Fragment;

    .line 3
    invoke-static {v0}, Landroidx/navigation/fragment/f;->a(Landroidx/fragment/app/Fragment;)Landroidx/navigation/y0;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/navigation/r2$i;->b:Ljava/lang/String;

    .line 9
    invoke-virtual {v0, v1}, Landroidx/navigation/y0;->D(Ljava/lang/String;)Landroidx/navigation/p0;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/navigation/r2$i;->d()Landroidx/navigation/p0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

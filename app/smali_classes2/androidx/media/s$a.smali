.class final Landroidx/media/s$a;
.super Landroid/media/VolumeProvider;
.source "VolumeProviderCompatApi21.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media/s;->a(IIILandroidx/media/s$b;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media/s$b;


# direct methods
.method constructor <init>(IIILandroidx/media/s$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p4, p0, Landroidx/media/s$a;->a:Landroidx/media/s$b;

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/media/VolumeProvider;-><init>(III)V

    .line 6
    return-void
.end method


# virtual methods
.method public onAdjustVolume(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media/s$a;->a:Landroidx/media/s$b;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media/s$b;->b(I)V

    .line 6
    return-void
.end method

.method public onSetVolumeTo(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media/s$a;->a:Landroidx/media/s$b;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media/s$b;->a(I)V

    .line 6
    return-void
.end method

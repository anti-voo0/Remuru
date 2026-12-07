.class public final synthetic Lcom/google/android/libraries/places/widget/model/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"


# direct methods
.method public static a(Landroid/os/Parcel;ILjava/lang/Integer;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 11
    return-void
.end method

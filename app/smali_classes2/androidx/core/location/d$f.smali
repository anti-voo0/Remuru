.class Landroidx/core/location/d$f;
.super Ljava/lang/Object;
.source "LocationCompat.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x22
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/location/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "f"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a(Landroid/location/Location;)F
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/location/Location;->getMslAltitudeAccuracyMeters()F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static b(Landroid/location/Location;)D
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/location/Location;->getMslAltitudeMeters()D

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method static c(Landroid/location/Location;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/location/Location;->hasMslAltitude()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static d(Landroid/location/Location;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/location/Location;->hasMslAltitudeAccuracy()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static e(Landroid/location/Location;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/location/Location;->removeMslAltitude()V

    .line 4
    return-void
.end method

.method static f(Landroid/location/Location;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/location/Location;->removeMslAltitudeAccuracy()V

    .line 4
    return-void
.end method

.method static g(Landroid/location/Location;F)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/location/Location;->setMslAltitudeAccuracyMeters(F)V

    .line 4
    return-void
.end method

.method static h(Landroid/location/Location;D)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroid/location/Location;->setMslAltitudeMeters(D)V

    .line 4
    return-void
.end method

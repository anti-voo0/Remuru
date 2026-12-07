.class public Lorg/webrtc/LibvpxVp9Encoder;
.super Lorg/webrtc/WrappedNativeVideoEncoder;
.source "LibvpxVp9Encoder.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lorg/webrtc/WrappedNativeVideoEncoder;-><init>()V

    .line 4
    return-void
.end method

.method static native nativeCreate(J)J
.end method

.method static native nativeIsSupported()Z
.end method


# virtual methods
.method public createNative(J)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Lorg/webrtc/LibvpxVp9Encoder;->nativeCreate(J)J

    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public isHardwareEncoder()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

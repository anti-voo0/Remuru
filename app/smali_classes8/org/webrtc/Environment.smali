.class public final Lorg/webrtc/Environment;
.super Ljava/lang/Object;
.source "Environment.java"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/Environment$Builder;
    }
.end annotation


# instance fields
.field private final webrtcEnv:J


# direct methods
.method private constructor <init>(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Lorg/webrtc/Environment;->nativeCreate(Ljava/lang/String;)J

    move-result-wide v0

    iput-wide v0, p0, Lorg/webrtc/Environment;->webrtcEnv:J

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;Lorg/webrtc/q0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lorg/webrtc/Environment;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public static builder()Lorg/webrtc/Environment$Builder;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lorg/webrtc/Environment$Builder;

    .line 3
    invoke-direct {v0}, Lorg/webrtc/Environment$Builder;-><init>()V

    .line 6
    return-object v0
.end method

.method private static native nativeCreate(Ljava/lang/String;)J
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
.end method

.method private static native nativeFree(J)V
.end method


# virtual methods
.method public close()V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lorg/webrtc/Environment;->webrtcEnv:J

    .line 3
    invoke-static {v0, v1}, Lorg/webrtc/Environment;->nativeFree(J)V

    .line 6
    return-void
.end method

.method public ref()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lorg/webrtc/Environment;->webrtcEnv:J

    .line 3
    return-wide v0
.end method
